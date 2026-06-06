package com.example.eventGatewayService.dto;

import java.math.BigDecimal;
import java.time.Instant;

public record ApplyTransactionRequest(
        String eventId,
        String accountId,
        String type,
        BigDecimal amount,
        Instant eventTimestamp
) {
}