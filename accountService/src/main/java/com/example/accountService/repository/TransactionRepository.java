package com.example.accountService.repository;


import com.example.accountService.model.TransactionEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TransactionRepository
        extends JpaRepository<TransactionEntity,Long> {

    List<TransactionEntity> findByAccountId(String accountId);

}