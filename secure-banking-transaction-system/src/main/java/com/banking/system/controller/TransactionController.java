package com.banking.system.controller;

import com.banking.system.dto.TransferRequest;
import com.banking.system.service.TransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {

    @Autowired
    private TransactionService transactionService;

    @PostMapping("/transfer")
    public String transferMoney(@RequestBody TransferRequest request) {

        transactionService.transferMoney(request);

        return "Money transferred successfully";
    }
}