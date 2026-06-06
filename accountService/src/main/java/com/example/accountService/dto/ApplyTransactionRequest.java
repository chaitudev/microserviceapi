package com.example.accountService.dto;


import java.math.BigDecimal;
import java.time.Instant;

public class ApplyTransactionRequest {

    private String eventId;
    private String accountId;
    private String type;
    private BigDecimal amount;
    private Instant eventTimestamp;

    public ApplyTransactionRequest() {
    }

    public ApplyTransactionRequest(String eventId,
                                   String accountId,
                                   String type,
                                   BigDecimal amount,
                                   Instant eventTimestamp) {
        this.eventId = eventId;
        this.accountId = accountId;
        this.type = type;
        this.amount = amount;
        this.eventTimestamp = eventTimestamp;
    }

    public String getEventId() {
        return eventId;
    }

    public void setEventId(String eventId) {
        this.eventId = eventId;
    }

    public String getAccountId() {
        return accountId;
    }

    public void setAccountId(String accountId) {
        this.accountId = accountId;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public Instant getEventTimestamp() {
        return eventTimestamp;
    }

    public void setEventTimestamp(Instant eventTimestamp) {
        this.eventTimestamp = eventTimestamp;
    }
}