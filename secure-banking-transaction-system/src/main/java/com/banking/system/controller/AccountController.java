package com.banking.system.controller;

import com.banking.system.dto.AccountRequest;
import com.banking.system.dto.AccountResponse;
import com.banking.system.service.AccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {

    @Autowired
    private AccountService accountService;

    @PostMapping
    public AccountResponse createAccount(
            @RequestBody AccountRequest request) {

        return accountService.createAccount(request);
    }

    @GetMapping("/{id}")
    public AccountResponse getAccountById(
            @PathVariable Long id) {

        return accountService.getAccountById(id);
    }
}