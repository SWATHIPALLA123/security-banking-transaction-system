package com.banking.system.service;

import com.banking.system.dto.TransferRequest;

public interface TransactionService {

    void transferMoney(TransferRequest request);

}