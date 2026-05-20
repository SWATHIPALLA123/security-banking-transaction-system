package com.banking.system.service.impl;

import com.banking.system.dto.LoginRequest;
import com.banking.system.dto.RegisterRequest;
import com.banking.system.entity.Role;
import com.banking.system.entity.User;
import com.banking.system.repository.UserRepository;
import com.banking.system.security.JwtTokenProvider;
import com.banking.system.service.AuthService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AuthServiceImpl
        implements AuthService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private JwtTokenProvider jwtTokenProvider;

    @Override
    public String register(
            RegisterRequest request) {

        User user = new User();

        user.setName(request.getName());

        user.setEmail(request.getEmail());

        user.setPassword(request.getPassword());

        user.setRole(Role.CUSTOMER);

        userRepository.save(user);

        return "User Registered Successfully";
    }

    @Override
    public String login(
            LoginRequest request) {

        User user =
                userRepository.findByEmail(
                        request.getEmail()
                );

        if (user == null) {

            return "User Not Found";
        }

        if (!user.getPassword()
                .equals(request.getPassword())) {

            return "Invalid Password";
        }

        return jwtTokenProvider.generateToken(
                user.getEmail()
        );
    }
}