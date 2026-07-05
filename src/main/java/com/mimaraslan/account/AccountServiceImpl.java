package com.mimaraslan.account;

import com.mimaraslan.account.dto.AccountRequest;
import com.mimaraslan.account.dto.AccountResponse;
import com.mimaraslan.account.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class AccountServiceImpl implements AccountService {

    private final AccountRepository repository;
    private final BCryptPasswordEncoder passwordEncoder;

    public AccountServiceImpl(AccountRepository repository) {
        this.repository = repository;
        this.passwordEncoder = new BCryptPasswordEncoder();
    }

    @Override
    public AccountResponse create(AccountRequest request) {
        Account account = new Account();
        account.setEmail(request.getEmail());
        account.setPassword(passwordEncoder.encode(request.getPassword()));
        account.setUsername(request.getUsername());
        account.setFirstName(request.getFirstName());
        account.setLastName(request.getLastName());
        account.setPhoneNumber(request.getPhoneNumber());

        Account saved = repository.save(account);
        return toResponse(saved);
    }

    @Override
    public AccountResponse getById(Long id) {
        Account account = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Account not found: " + id));
        return toResponse(account);
    }

    @Override
    public List<AccountResponse> getAll() {
        return repository.findAll().stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public AccountResponse update(Long id, AccountRequest request) {
        Account account = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Account not found: " + id));

        if (request.getEmail() != null) account.setEmail(request.getEmail());
        if (request.getPassword() != null) account.setPassword(passwordEncoder.encode(request.getPassword()));
        if (request.getUsername() != null) account.setUsername(request.getUsername());
        if (request.getFirstName() != null) account.setFirstName(request.getFirstName());
        if (request.getLastName() != null) account.setLastName(request.getLastName());
        if (request.getPhoneNumber() != null) account.setPhoneNumber(request.getPhoneNumber());

        Account saved = repository.save(account);
        return toResponse(saved);
    }

    @Override
    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException("Account not found: " + id);
        }
        repository.deleteById(id);
    }

    private AccountResponse toResponse(Account a) {
        return new AccountResponse(a.getId(), a.getEmail(), a.getUsername(), a.getFirstName(), a.getLastName(), a.getPhoneNumber());
    }
}

