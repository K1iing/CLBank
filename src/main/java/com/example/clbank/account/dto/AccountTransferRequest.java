package com.example.clbank.account.dto;

import java.math.BigDecimal;

public record AccountTransferRequest(BigDecimal balance, String accountNumber, String accountNumberOther) {
}
