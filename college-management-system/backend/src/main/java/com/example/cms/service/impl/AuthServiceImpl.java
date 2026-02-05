package com.example.cms.service.impl;

import com.example.cms.config.JwtTokenProvider;
import com.example.cms.dto.AuthRequest;
import com.example.cms.dto.AuthResponse;
import com.example.cms.dto.RegisterRequest;
import com.example.cms.entity.Role;
import com.example.cms.entity.User;
import com.example.cms.repository.RoleRepository;
import com.example.cms.repository.UserRepository;
import com.example.cms.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Collections;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder encoder;
    private final AuthenticationManager authManager;
    private final JwtTokenProvider tokenProvider;

    @Override
    public void register(RegisterRequest request) {
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new IllegalArgumentException("User is already registered. Please login to the application.");
        }

        Role userRole = roleRepository.findByName("ROLE_USER")
                .orElseGet(() -> roleRepository.save(Role.builder().name("ROLE_USER").build()));

        User user = User.builder()
                .email(request.getEmail())
                .password(encoder.encode(request.getPassword()))
                .roles(Collections.singleton(userRole))
                .build();

        userRepository.save(user);
    }

    @Override
    public AuthResponse login(AuthRequest request) {
        Authentication authentication = authManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getEmail(), request.getPassword()));

        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new IllegalArgumentException("Invalid credentials"));

        String token = tokenProvider.createToken(user);
        long expiresIn = 3600000L; // same as configured in properties

        return new AuthResponse(token, "Bearer", expiresIn);
    }
}
