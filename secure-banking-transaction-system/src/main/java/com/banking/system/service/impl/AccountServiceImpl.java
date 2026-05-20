package com.banking.system.service.impl;

import com.banking.system.dto.AccountRequest;
import com.banking.system.dto.AccountResponse;
import com.banking.system.entity.Account;
import com.banking.system.exception.ResourceNotFoundException;
import com.banking.system.repository.AccountRepository;
import com.banking.system.service.AccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AccountServiceImpl
        implements AccountService {

    @Autowired
    private AccountRepository accountRepository;

    @Override
    public AccountResponse createAccount(
            AccountRequest request) {

        Account account = new Account();

        account.setAccountHolderName(
                request.getAccountHolderName()
        );

        account.setBalance(
                request.getBalance()
        );

        Account savedAccount =
                accountRepository.save(account);

        return new AccountResponse(
                savedAccount.getId(),
                savedAccount.getAccountHolderName(),
                savedAccount.getBalance()
        );
    }

    @Override
    public AccountResponse getAccountById(
            Long id) {

        Account account =
                accountRepository.findById(id)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Account not found"
                                )
                        );

        return new AccountResponse(
                account.getId(),
                account.getAccountHolderName(),
                account.getBalance()
        );
    }
}