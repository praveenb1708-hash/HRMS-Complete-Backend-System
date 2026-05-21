package com.hrmc.service;

import com.hrmc.dto.request.LoginRequest;
import com.hrmc.dto.request.RegisterRequest;
import com.hrmc.dto.response.AuthResponse;

public interface AuthService {

    AuthResponse register(RegisterRequest request);

    AuthResponse login(LoginRequest request);
}