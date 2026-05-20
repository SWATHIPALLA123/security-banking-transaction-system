package com.banking.system.service;

import com.banking.system.dto.LoginRequest;
import com.banking.system.dto.RegisterRequest;

public interface AuthService {

    String register(RegisterRequest request);

    String login(LoginRequest request);
}