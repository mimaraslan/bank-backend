package com.mimaraslan.account;

import com.mimaraslan.account.dto.AccountRequest;
import com.mimaraslan.account.dto.AccountResponse;

import java.util.List;

public interface AccountService {
    AccountResponse create(AccountRequest request);
    AccountResponse getById(Long id);
    List<AccountResponse> getAll();
    AccountResponse update(Long id, AccountRequest request);
    void delete(Long id);
}

