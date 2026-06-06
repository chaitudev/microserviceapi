package com.example.accountService.controller;


import com.example.accountService.dto.ApplyTransactionRequest;
import com.example.accountService.dto.BalanceResponse;
import com.example.accountService.service.AccountService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/accounts")
public class AccountController {

    private final AccountService service;

    public AccountController(AccountService service) {
        this.service = service;
    }

    @PostMapping("/{accountId}/transactions")
    public ResponseEntity<Void> apply(
            @PathVariable String accountId,
            @RequestBody ApplyTransactionRequest request) {

        service.apply(request);

        return ResponseEntity.ok().build();
    }

    @GetMapping("/{accountId}/balance")
    public BalanceResponse balance(
            @PathVariable String accountId) {

        return service.balance(accountId);
    }
}