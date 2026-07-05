package com.mimaraslan.transfer.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class TransferResponse {

    private Long id;
    private Long fromLedgerId;
    private Long toLedgerId;
    private Long fromAccountId;
    private Long toAccountId;
    private BigDecimal amount;
    private String currency;
    private LocalDateTime transferredAt;

    public TransferResponse() {}

    public TransferResponse(Long id, Long fromLedgerId, Long toLedgerId, Long fromAccountId,
                            Long toAccountId, BigDecimal amount, String currency, LocalDateTime transferredAt) {
        this.id = id;
        this.fromLedgerId = fromLedgerId;
        this.toLedgerId = toLedgerId;
        this.fromAccountId = fromAccountId;
        this.toAccountId = toAccountId;
        this.amount = amount;
        this.currency = currency;
        this.transferredAt = transferredAt;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getFromLedgerId() { return fromLedgerId; }
    public void setFromLedgerId(Long fromLedgerId) { this.fromLedgerId = fromLedgerId; }

    public Long getToLedgerId() { return toLedgerId; }
    public void setToLedgerId(Long toLedgerId) { this.toLedgerId = toLedgerId; }

    public Long getFromAccountId() { return fromAccountId; }
    public void setFromAccountId(Long fromAccountId) { this.fromAccountId = fromAccountId; }

    public Long getToAccountId() { return toAccountId; }
    public void setToAccountId(Long toAccountId) { this.toAccountId = toAccountId; }

    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }

    public String getCurrency() { return currency; }
    public void setCurrency(String currency) { this.currency = currency; }

    public LocalDateTime getTransferredAt() { return transferredAt; }
    public void setTransferredAt(LocalDateTime transferredAt) { this.transferredAt = transferredAt; }
}
