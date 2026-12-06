package com.example.clbank.account.service;

import com.example.clbank.account.dto.AccountRequest;
import com.example.clbank.account.dto.AccountResponse;
import com.example.clbank.account.dto.AccountSakeRequest;
import com.example.clbank.account.dto.AccountTransferRequest;
import com.example.clbank.account.entity.AccountEntity;
import com.example.clbank.account.enums.AccountStatus;
import com.example.clbank.account.repository.AccountRepository;
import com.example.clbank.transaction.service.TransactionService;
import io.awspring.cloud.sqs.operations.SqsTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.UUID;

@Service
public class AccountService {

    private final AccountRepository accountRepository;
    private final TransactionService transactionService;
    private final SqsTemplate sqsTemplate;
    private final String queueName;

    public AccountService(AccountRepository accountRepository, TransactionService transactionService, SqsTemplate sqsTemplate, @Value("${aws.sqs.queue-url}") String queueName) {
        this.accountRepository = accountRepository;
        this.sqsTemplate = sqsTemplate;
        this.queueName = queueName;
        this.transactionService = transactionService;
    }

    @Transactional
    public AccountResponse createAccount(AccountRequest request) {

        AccountEntity accountEntity = new AccountEntity();
        accountEntity.setAccountNumber(request.accountNumber());
        accountEntity.setDocumentNumber(request.documentNumber());
        accountEntity.setHolderName(request.holderName());
        accountEntity.setStatus(AccountStatus.ACTIVE);

        AccountEntity account = accountRepository.save(accountEntity);
        return new AccountResponse(account);

    }

    @Transactional(readOnly = true)
    public Page<AccountResponse> findAll(Pageable pageable) {
        return accountRepository.findAll(pageable).map(AccountResponse::new);
    }

    @Transactional(readOnly = true)
    public AccountResponse getById(String id) {
        return new AccountResponse(accountRepository.getReferenceById(UUID.fromString(id)));
    }

    @Transactional
    public AccountResponse transferBalance(AccountTransferRequest accountTransferRequest) {
        //Conta principal
        AccountEntity accountMe = accountRepository.getByAccountNumber(accountTransferRequest.accountNumber())
                .orElseThrow(() -> new RuntimeException("Conta principal não encontrada"));

        if (!accountMe.getStatus().equals(AccountStatus.ACTIVE)) {
            throw new RuntimeException("Essa conta não está disponivel");
        }

        if (accountMe.getBalance().compareTo(accountTransferRequest.balance()) < 0) {
            throw new RuntimeException("Saldo insuficiente");
        }

        //Conta destinada
        AccountEntity accountOther = accountRepository.getByAccountNumber(accountTransferRequest.accountNumberOther())
                .orElseThrow(() -> new RuntimeException("Conta do destinatario não encontrada"));


        if (accountMe.getUuid().equals(accountOther.getUuid())) {
            throw new RuntimeException("Não é possivel transferir para a mesma conta");
        }

        //Subtração da conta principal
        accountMe.setBalance(accountMe.getBalance().subtract(accountTransferRequest.balance()));

        //Envio para outra conta
        accountOther.setBalance(accountOther.getBalance().add(accountTransferRequest.balance()));

        transactionService.transferTransaction(accountTransferRequest.balance(), accountMe, accountOther);

        sqsTemplate.send(queueName, accountTransferRequest.toString());

        return new AccountResponse(accountMe);
    }

    @Transactional
    public AccountResponse sakeBalance(AccountSakeRequest accountSakeRequest) {

        AccountEntity accountMe = accountRepository.getByAccountNumber(accountSakeRequest.accountNumber())
                .orElseThrow(() -> new RuntimeException("Conta principal não encontrada"));

        if (accountMe.getBalance().compareTo(accountSakeRequest.balance()) < 0) {
            throw new RuntimeException("Saldo insuficiente");
        }

        accountMe.setBalance(accountMe.getBalance().subtract(accountSakeRequest.balance()));

        transactionService.sakeTransaction(accountSakeRequest.balance(), accountMe);

        sqsTemplate.send(queueName, accountSakeRequest.toString());

        return new AccountResponse(accountMe);
    }

    public AccountResponse desativeAccount(String id) {
        AccountEntity accountMe = accountRepository.findById(UUID.fromString(id))
                .orElseThrow(() -> new RuntimeException("Conta não encontrada"));

        accountMe.setStatus(AccountStatus.CLOSED);

        return new AccountResponse(accountRepository.save(accountMe));
    }

    public AccountResponse activeAccount(String id) {
        AccountEntity accountMe = accountRepository.findById(UUID.fromString(id))
                .orElseThrow(() -> new RuntimeException("Conta não encontrada"));

        accountMe.setStatus(AccountStatus.ACTIVE);

        return new AccountResponse(accountRepository.save(accountMe));
    }

    public AccountResponse blockedAccount(String id) {
        AccountEntity accountMe = accountRepository.findById(UUID.fromString(id))
                .orElseThrow(() -> new RuntimeException("Conta não encontrada"));

        accountMe.setStatus(AccountStatus.BLOCKED);

        return new AccountResponse(accountRepository.save(accountMe));
    }
}

