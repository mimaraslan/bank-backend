package com.mimaraslan.transfer;

import com.mimaraslan.account.exception.ResourceNotFoundException;
import com.mimaraslan.ledger.Ledger;
import com.mimaraslan.ledger.LedgerRepository;
import com.mimaraslan.transfer.dto.TransferRequest;
import com.mimaraslan.transfer.dto.TransferResponse;
import com.mimaraslan.transfer.exception.InsufficientBalanceException;
import com.mimaraslan.transfer.exception.InvalidTransferException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class TransferServiceImpl implements TransferService {

    private final TransferRepository transferRepository;
    private final LedgerRepository ledgerRepository;

    public TransferServiceImpl(TransferRepository transferRepository, LedgerRepository ledgerRepository) {
        this.transferRepository = transferRepository;
        this.ledgerRepository = ledgerRepository;
    }

    @Override
    public TransferResponse transfer(TransferRequest request) {
        if (request.getAmount() == null || request.getAmount().compareTo(BigDecimal.ZERO) <= 0) {
            throw new InvalidTransferException("Transfer amount must be greater than zero");
        }

        Long fromLedgerId = request.getFromLedgerId();
        Long toLedgerId = request.getToLedgerId();

        if (fromLedgerId == null || toLedgerId == null) {
            throw new InvalidTransferException("fromLedgerId and toLedgerId are required");
        }

        if (fromLedgerId.equals(toLedgerId)) {
            throw new InvalidTransferException("Cannot transfer to the same ledger");
        }

        Ledger first;
        Ledger second;
        if (fromLedgerId < toLedgerId) {
            first = findLedgerForUpdate(fromLedgerId);
            second = findLedgerForUpdate(toLedgerId);
        } else {
            first = findLedgerForUpdate(toLedgerId);
            second = findLedgerForUpdate(fromLedgerId);
        }

        Ledger fromLedger = fromLedgerId.equals(first.getId()) ? first : second;
        Ledger toLedger = toLedgerId.equals(first.getId()) ? first : second;

        if (!fromLedger.getCurrency().equals(toLedger.getCurrency())) {
            throw new InvalidTransferException(
                    "Currency mismatch: " + fromLedger.getCurrency() + " vs " + toLedger.getCurrency());
        }

        if (fromLedger.getBalance().compareTo(request.getAmount()) < 0) {
            throw new InsufficientBalanceException(
                    "Insufficient balance on ledger: " + fromLedgerId);
        }

        fromLedger.setBalance(fromLedger.getBalance().subtract(request.getAmount()));
        toLedger.setBalance(toLedger.getBalance().add(request.getAmount()));

        Transfer transfer = new Transfer();
        transfer.setFromLedger(fromLedger);
        transfer.setToLedger(toLedger);
        transfer.setAmount(request.getAmount());
        transfer.setCurrency(fromLedger.getCurrency());

        return toResponse(transferRepository.save(transfer));
    }

    @Override
    public List<TransferResponse> getAll(Long accountId, Long ledgerId) {
        List<Transfer> transfers;
        if (ledgerId != null) {
            transfers = transferRepository.findByLedgerId(ledgerId);
        } else if (accountId != null) {
            transfers = transferRepository.findByAccountId(accountId);
        } else {
            transfers = transferRepository.findAllByOrderByTransferredAtDesc();
        }
        return transfers.stream().map(this::toResponse).collect(Collectors.toList());
    }

    @Override
    public TransferResponse getById(Long id) {
        Transfer transfer = transferRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Transfer not found: " + id));
        return toResponse(transfer);
    }

    private Ledger findLedgerForUpdate(Long ledgerId) {
        return ledgerRepository.findByIdForUpdate(ledgerId)
                .orElseThrow(() -> new ResourceNotFoundException("Ledger not found: " + ledgerId));
    }

    private TransferResponse toResponse(Transfer transfer) {
        return new TransferResponse(
                transfer.getId(),
                transfer.getFromLedger().getId(),
                transfer.getToLedger().getId(),
                transfer.getFromLedger().getAccount().getId(),
                transfer.getToLedger().getAccount().getId(),
                transfer.getAmount(),
                transfer.getCurrency(),
                transfer.getTransferredAt()
        );
    }
}
