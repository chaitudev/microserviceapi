package com.example.eventGatewayService.client;

import com.example.eventGatewayService.dto.ApplyTransactionRequest;
import com.example.eventGatewayService.trace.TraceFilter;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import org.slf4j.MDC;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class AccountServiceClient {

    private final RestTemplate restTemplate;

    @Value("${account.service.url}")
    private String accountUrl;

    public AccountServiceClient() {
        this.restTemplate = new RestTemplate();
    }

    @Retry(name="accountService")
    @CircuitBreaker(
            name="accountService",
            fallbackMethod="fallback")
    public void applyTransaction(
            String accountId,
            ApplyTransactionRequest request) {

        HttpHeaders headers = new HttpHeaders();

        headers.set(
                "X-Trace-Id",
                MDC.get(TraceFilter.TRACE_ID)
        );

        HttpEntity<?> entity =
                new HttpEntity<>(request,headers);

        restTemplate.exchange(
                accountUrl
                        + "/accounts/"
                        + accountId
                        + "/transactions",
                HttpMethod.POST,
                entity,
                Void.class
        );
    }

    public void fallback(
            String accountId,
            ApplyTransactionRequest request,
            Throwable ex) {

        throw new RuntimeException(
                "Account Service unavailable");
    }
}