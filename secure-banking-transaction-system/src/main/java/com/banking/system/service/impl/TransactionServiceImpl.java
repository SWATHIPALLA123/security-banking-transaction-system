package com.banking.system.service.impl;

import com.banking.system.audit.AuditLogger;
import com.banking.system.dto.TransferRequest;
import com.banking.system.entity.Account;
import com.banking.system.entity.Transaction;
import com.banking.system.exception.ResourceNotFoundException;
import com.banking.system.repository.AccountRepository;
import com.banking.system.repository.TransactionRepository;
import com.banking.system.service.TransactionService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import jakarta.transaction.Transactional;

@Service
public class TransactionServiceImpl implements TransactionService {

    @Autowired
    private AccountRepository accountRepository;

    @Autowired
    private TransactionRepository transactionRepository;

    @Autowired
    private AuditLogger auditLogger;

    @Override
    @Transactional
    public void transferMoney(TransferRequest request) {

        Account fromAccount =
                accountRepository.findById(
                        request.getFromAccountId()
                ).orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Sender account not found"
                        )
                );

        Account toAccount =
                accountRepository.findById(
                        request.getToAccountId()
                ).orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Receiver account not found"
                        )
                );

        if (fromAccount.getBalance() < request.getAmount()) {
            throw new RuntimeException("Insufficient balance");
        }

        fromAccount.setBalance(
                fromAccount.getBalance() - request.getAmount()
        );

        toAccount.setBalance(
                toAccount.getBalance() + request.getAmount()
        );

        accountRepository.save(fromAccount);
        accountRepository.save(toAccount);

        Transaction transaction = new Transaction();

        transaction.setFromAccount(fromAccount);
        transaction.setToAccount(toAccount);
        transaction.setAmount(request.getAmount());

        transactionRepository.save(transaction);

        auditLogger.log(
                "Transferred "
                        + request.getAmount()
                        + " from Account "
                        + request.getFromAccountId()
                        + " to Account "
                        + request.getToAccountId()
        );
    }
}