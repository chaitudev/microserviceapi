package com.example.accountService.service;


import com.example.accountService.dto.ApplyTransactionRequest;
import com.example.accountService.dto.BalanceResponse;
import com.example.accountService.model.TransactionEntity;
import com.example.accountService.model.TransactionType;
import com.example.accountService.repository.TransactionRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class AccountService {

    private final TransactionRepository repository;

    public AccountService(TransactionRepository repository) {
        this.repository = repository;
    }

    public void apply(ApplyTransactionRequest request) {

        TransactionEntity tx = new TransactionEntity();

        tx.setEventId(request.getEventId());
        tx.setAccountId(request.getAccountId());
        tx.setType(TransactionType.valueOf(request.getType()));
        tx.setAmount(request.getAmount());
        tx.setEventTimestamp(request.getEventTimestamp());

        repository.save(tx);
    }

    public BalanceResponse balance(String accountId) {

        BigDecimal balance =
                repository.findByAccountId(accountId)
                        .stream()
                        .map(tx -> tx.getType() == TransactionType.CREDIT
                                ? tx.getAmount()
                                : tx.getAmount().negate())
                        .reduce(BigDecimal.ZERO, BigDecimal::add);

        return new BalanceResponse(accountId,balance);
    }
}