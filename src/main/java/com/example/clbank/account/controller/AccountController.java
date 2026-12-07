package com.example.clbank.account.controller;

import com.example.clbank.account.dto.AccountRequest;
import com.example.clbank.account.dto.AccountResponse;
import com.example.clbank.account.dto.AccountSakeRequest;
import com.example.clbank.account.dto.AccountTransferRequest;
import com.example.clbank.account.service.AccountService;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("account")
@AllArgsConstructor
public class AccountController {

    private final AccountService accountService;

    @GetMapping
    public Page<AccountResponse> findAll(@PageableDefault(size = 10) Pageable pageable) {
        return accountService.findAll(pageable);
    }

    @PostMapping("/create")
    public AccountResponse createAccount(@RequestBody AccountRequest accountRequest) {
        return accountService.createAccount(accountRequest);
    }

    @GetMapping("/{id}")
    public AccountResponse findAll(@PathVariable String id) {
        return accountService.getById(id);
    }

    @PostMapping("/transfer")
    public AccountResponse transferBalance(@RequestBody AccountTransferRequest accountTransferRequest) {
        return accountService.transferBalance(accountTransferRequest);
    }

    @PostMapping("/sake")
    public AccountResponse sakeBalance(@RequestBody AccountSakeRequest sakeRequest) {
        return accountService.sakeBalance(sakeRequest);
    }

    @PutMapping("/desative/{id}")
    public AccountResponse desativeAccount(@PathVariable String id) {
        return accountService.desativeAccount(id);
    }

    @PutMapping("/block/{id}")
    public AccountResponse blockAccount(@PathVariable String id) {
        return accountService.blockedAccount(id);
    }

    @PutMapping("/active/{id}")
    public AccountResponse activeAccount(@PathVariable String id) {
        return accountService.activeAccount(id);
    }
}
