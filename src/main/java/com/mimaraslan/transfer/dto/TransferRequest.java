package com.mimaraslan.transfer.dto;

import java.math.BigDecimal;

public class TransferRequest {

    private Long fromLedgerId;
    private Long toLedgerId;
    private BigDecimal amount;

    public TransferRequest() {}

    public Long getFromLedgerId() { return fromLedgerId; }
    public void setFromLedgerId(Long fromLedgerId) { this.fromLedgerId = fromLedgerId; }

    public Long getToLedgerId() { return toLedgerId; }
    public void setToLedgerId(Long toLedgerId) { this.toLedgerId = toLedgerId; }

    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }
}
