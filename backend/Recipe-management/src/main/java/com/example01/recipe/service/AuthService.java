package com.example01.recipe.service;

import org.springframework.stereotype.Service;

import com.example01.recipe.dto.LoginRequest;
import com.example01.recipe.dto.LoginResponse;

@Service
public class AuthService {

    public LoginResponse login(LoginRequest request) {

        // 仮：ベタ書き認証（後でDBにする）
        if ("test@example.com".equals(request.getEmail())
            && "password".equals(request.getPassword())) {

            return new LoginResponse("dummy-token", "login success");
        }

        throw new RuntimeException("Invalid credentials");
    }
}