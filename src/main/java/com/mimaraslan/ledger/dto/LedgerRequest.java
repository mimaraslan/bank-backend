package com.mimaraslan.ledger.dto;

import java.math.BigDecimal;

public class LedgerRequest {

    private String name;
    private BigDecimal balance;
    private String currency;

    public LedgerRequest() {}

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public BigDecimal getBalance() { return balance; }
    public void setBalance(BigDecimal balance) { this.balance = balance; }

    public String getCurrency() { return currency; }
    public void setCurrency(String currency) { this.currency = currency; }
}
