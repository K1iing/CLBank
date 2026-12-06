package com.example.clbank.account.dto;

import com.example.clbank.account.entity.AccountEntity;
import com.example.clbank.account.enums.AccountStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AccountResponse {
    private UUID uuid;
    private String accountNumber;
    private String holderName;
    private String documentNumber;
    private BigDecimal balance;
    private AccountStatus status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public AccountResponse(AccountEntity accountEntity
    ) {
        this.uuid = accountEntity.getUuid();
        this.accountNumber = accountEntity.getAccountNumber();
        this.holderName = accountEntity.getHolderName();
        this.documentNumber = accountEntity.getDocumentNumber();
        this.balance = accountEntity.getBalance();
        this.status = accountEntity.getStatus();
        this.createdAt = accountEntity.getCreatedAt();
        this.updatedAt = accountEntity.getUpdatedAt();
    }
}
