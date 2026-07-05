package com.mimaraslan.ledger;

import com.mimaraslan.ledger.dto.LedgerRequest;
import com.mimaraslan.ledger.dto.LedgerResponse;

import java.util.List;

public interface LedgerService {

    LedgerResponse create(Long accountId, LedgerRequest request);

    List<LedgerResponse> getAllByAccountId(Long accountId);

    LedgerResponse getById(Long accountId, Long ledgerId);

    LedgerResponse update(Long accountId, Long ledgerId, LedgerRequest request);

    void delete(Long accountId, Long ledgerId);
}
