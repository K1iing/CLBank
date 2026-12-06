package com.example.clbank.account.dto;

import java.math.BigDecimal;

public record AccountSakeRequest(String accountNumber, BigDecimal balance) {
}
