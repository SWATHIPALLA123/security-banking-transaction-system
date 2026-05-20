package com.banking.system.dto;

import lombok.Data;

@Data
public class AccountRequest {

    private String accountHolderName;

    private Double balance;
}