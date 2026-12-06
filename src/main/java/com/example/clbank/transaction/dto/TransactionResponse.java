package com.example.clbank.transaction.dto;

import com.example.clbank.transaction.entity.TransactionEntity;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
public class TransactionResponse {

    private String uuid;
    private String sourceAccount;
    private String destinationAccount;
    private String transactionalType;
    private BigDecimal amount;
    private LocalDateTime createdAt;

    public TransactionResponse(TransactionEntity entity) {
        this.uuid = String.valueOf(entity.getUuid());
        this.sourceAccount = String.valueOf(entity.getSourceAccount().getUuid());
        this.destinationAccount = entity.getDestinationAccount() != null ? String.valueOf(entity.getDestinationAccount().getUuid()) : "";
        this.transactionalType = String.valueOf(entity.getTransactionalType());
        this.amount = entity.getAmount();
        this.createdAt = entity.getCreatedAt();
    }
}
