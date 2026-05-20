package com.banking.system.validation;

import com.banking.system.dto.AccountRequest;
import org.springframework.stereotype.Component;

@Component
public class AccountValidator {

    public void validateAccount(
            AccountRequest request) {

        if (request.getAccountHolderName() == null
                || request.getAccountHolderName().isEmpty()) {

            throw new IllegalArgumentException(
                    "Account holder name is required"
            );
        }

        if (request.getBalance() == null
                || request.getBalance() < 0) {

            throw new IllegalArgumentException(
                    "Invalid balance amount"
            );
        }
    }
}