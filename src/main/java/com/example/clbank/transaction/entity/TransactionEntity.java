package com.example.clbank.transaction.entity;

import com.example.clbank.account.entity.AccountEntity;
import com.example.clbank.transaction.enums.TransactionalType;
import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "tb_transaction")
@Data
public class TransactionEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID uuid;

    @ManyToOne
    @JoinColumn(name = "source_account_id")
    private AccountEntity sourceAccount;

    @ManyToOne
    @JoinColumn(name = "destination_account_id")
    private AccountEntity destinationAccount;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TransactionalType transactionalType;

    @Column(nullable = false, precision = 19, scale = 2)
    private BigDecimal amount;

    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @PrePersist
    void onCreate() {
        createdAt = LocalDateTime.now();
    }
}
