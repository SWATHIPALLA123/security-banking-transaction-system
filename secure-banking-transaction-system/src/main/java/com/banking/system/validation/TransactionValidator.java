package com.banking.system.validation;

import com.banking.system.dto.TransferRequest;
import org.springframework.stereotype.Component;

@Component
public class TransactionValidator {

    public void validateTransfer(
            TransferRequest request) {

        if (request.getFromAccountId() == null) {

            throw new IllegalArgumentException(
                    "Sender account id is required"
            );
        }

        if (request.getToAccountId() == null) {

            throw new IllegalArgumentException(
                    "Receiver account id is required"
            );
        }

        if (request.getAmount() == null
                || request.getAmount() <= 0) {

            throw new IllegalArgumentException(
                    "Transfer amount must be greater than zero"
            );
        }

        if (request.getFromAccountId()
                .equals(request.getToAccountId())) {

            throw new IllegalArgumentException(
                    "Sender and receiver accounts cannot be same"
            );
        }
    }
}