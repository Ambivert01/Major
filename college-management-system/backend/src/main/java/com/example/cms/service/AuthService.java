package com.example.cms.service;

import com.example.cms.dto.AuthRequest;
import com.example.cms.dto.AuthResponse;
import com.example.cms.dto.RegisterRequest;

public interface AuthService {
    void register(RegisterRequest request);
    AuthResponse login(AuthRequest request);
}
