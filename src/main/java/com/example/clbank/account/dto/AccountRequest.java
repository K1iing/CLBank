package com.example.clbank.account.dto;

public record AccountRequest(String accountNumber,
                             String holderName,
                             String documentNumber) {
}
