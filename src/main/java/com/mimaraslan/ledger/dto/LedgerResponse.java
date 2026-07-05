package com.mimaraslan.ledger.dto;

import java.math.BigDecimal;

public class LedgerResponse {

    private Long id;
    private Long accountId;
    private String name;
    private BigDecimal balance;
    private String currency;

    public LedgerResponse() {}

    public LedgerResponse(Long id, Long accountId, String name, BigDecimal balance, String currency) {
        this.id = id;
        this.accountId = accountId;
        this.name = name;
        this.balance = balance;
        this.currency = currency;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getAccountId() { return accountId; }
    public void setAccountId(Long accountId) { this.accountId = accountId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public BigDecimal getBalance() { return balance; }
    public void setBalance(BigDecimal balance) { this.balance = balance; }

    public String getCurrency() { return currency; }
    public void setCurrency(String currency) { this.currency = currency; }
}
