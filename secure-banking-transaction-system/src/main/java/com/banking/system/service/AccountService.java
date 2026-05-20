package com.banking.system.service;

import com.banking.system.dto.AccountRequest;
import com.banking.system.dto.AccountResponse;

public interface AccountService {

    AccountResponse createAccount(
            AccountRequest request);

    AccountResponse getAccountById(Long id);
}