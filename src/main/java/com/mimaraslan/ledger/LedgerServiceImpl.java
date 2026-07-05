package com.mimaraslan.ledger;

import com.mimaraslan.account.Account;
import com.mimaraslan.account.AccountRepository;
import com.mimaraslan.account.exception.ResourceNotFoundException;
import com.mimaraslan.ledger.dto.LedgerRequest;
import com.mimaraslan.ledger.dto.LedgerResponse;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class LedgerServiceImpl implements LedgerService {

    private final LedgerRepository ledgerRepository;
    private final AccountRepository accountRepository;

    public LedgerServiceImpl(LedgerRepository ledgerRepository, AccountRepository accountRepository) {
        this.ledgerRepository = ledgerRepository;
        this.accountRepository = accountRepository;
    }

    @Override
    public LedgerResponse create(Long accountId, LedgerRequest request) {
        Account account = findAccount(accountId);

        Ledger ledger = new Ledger();
        ledger.setAccount(account);
        ledger.setName(request.getName());
        ledger.setBalance(request.getBalance());
        ledger.setCurrency(request.getCurrency());

        return toResponse(ledgerRepository.save(ledger));
    }

    @Override
    public List<LedgerResponse> getAllByAccountId(Long accountId) {
        findAccount(accountId);
        return ledgerRepository.findByAccountId(accountId).stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public LedgerResponse getById(Long accountId, Long ledgerId) {
        findAccount(accountId);
        Ledger ledger = ledgerRepository.findByIdAndAccountId(ledgerId, accountId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Ledger not found: " + ledgerId + " for account: " + accountId));
        return toResponse(ledger);
    }

    @Override
    public LedgerResponse update(Long accountId, Long ledgerId, LedgerRequest request) {
        findAccount(accountId);
        Ledger ledger = ledgerRepository.findByIdAndAccountId(ledgerId, accountId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Ledger not found: " + ledgerId + " for account: " + accountId));

        if (request.getName() != null) ledger.setName(request.getName());
        if (request.getBalance() != null) ledger.setBalance(request.getBalance());
        if (request.getCurrency() != null) ledger.setCurrency(request.getCurrency());

        return toResponse(ledgerRepository.save(ledger));
    }

    @Override
    public void delete(Long accountId, Long ledgerId) {
        findAccount(accountId);
        if (!ledgerRepository.existsByIdAndAccountId(ledgerId, accountId)) {
            throw new ResourceNotFoundException(
                    "Ledger not found: " + ledgerId + " for account: " + accountId);
        }
        ledgerRepository.deleteById(ledgerId);
    }

    private Account findAccount(Long accountId) {
        return accountRepository.findById(accountId)
                .orElseThrow(() -> new ResourceNotFoundException("Account not found: " + accountId));
    }

    private LedgerResponse toResponse(Ledger ledger) {
        return new LedgerResponse(
                ledger.getId(),
                ledger.getAccount().getId(),
                ledger.getName(),
                ledger.getBalance(),
                ledger.getCurrency()
        );
    }
}
