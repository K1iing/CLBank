package com.example.clbank.transaction.service;

import com.example.clbank.account.entity.AccountEntity;
import com.example.clbank.transaction.dto.TransactionResponse;
import com.example.clbank.transaction.entity.TransactionEntity;
import com.example.clbank.transaction.enums.TransactionalType;
import com.example.clbank.transaction.repository.TransactionRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
@AllArgsConstructor
public class TransactionService {

    private final TransactionRepository transactionRepository;

    public List<TransactionResponse> findAll() {
        return transactionRepository.findAll().stream().map(TransactionResponse::new).toList();
    }

    public void transferTransaction(BigDecimal balance, AccountEntity accountMe, AccountEntity accountOther) {
        TransactionEntity transaction = new TransactionEntity();
        transaction.setAmount(balance);
        transaction.setSourceAccount(accountMe);
        transaction.setDestinationAccount(accountOther);
        transaction.setTransactionalType(TransactionalType.TRANSFER);
        transactionRepository.save(transaction);
    }


    public void sakeTransaction(BigDecimal balance, AccountEntity accountMe) {
        TransactionEntity transaction = new TransactionEntity();
        transaction.setAmount(balance);
        transaction.setSourceAccount(accountMe);
        transaction.setDestinationAccount(null);
        transaction.setTransactionalType(TransactionalType.WITHDRAW);
        transactionRepository.save(transaction);
    }
}
