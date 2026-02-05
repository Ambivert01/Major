package com.example.cms;

import com.example.cms.config.JwtTokenProvider;
import com.example.cms.dto.AuthRequest;
import com.example.cms.dto.RegisterRequest;
import com.example.cms.entity.Role;
import com.example.cms.entity.User;
import com.example.cms.repository.RoleRepository;
import com.example.cms.repository.UserRepository;
import com.example.cms.service.impl.AuthServiceImpl;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class AuthServiceTests {

    @Test
    void registerShouldCreateUser() {
        UserRepository userRepo = mock(UserRepository.class);
        RoleRepository roleRepo = mock(RoleRepository.class);
        PasswordEncoder encoder = mock(PasswordEncoder.class);
        AuthenticationManager authManager = mock(AuthenticationManager.class);
        JwtTokenProvider tokenProvider = mock(JwtTokenProvider.class);

        when(userRepo.existsByEmail("test@example.com")).thenReturn(false);
        when(encoder.encode("password")).thenReturn("encoded");
        when(roleRepo.findByName("ROLE_USER"))
                .thenReturn(Optional.of(Role.builder().id(1L).name("ROLE_USER").build()));

        AuthServiceImpl service = new AuthServiceImpl(
                userRepo, roleRepo, encoder, authManager, tokenProvider);

        RegisterRequest req = new RegisterRequest();
        req.setEmail("test@example.com");
        req.setPassword("password");

        service.register(req);

        verify(userRepo, times(1)).save(Mockito.any(User.class));
    }

    @Test
    void loginShouldReturnToken() {
        UserRepository userRepo = mock(UserRepository.class);
        RoleRepository roleRepo = mock(RoleRepository.class);
        PasswordEncoder encoder = mock(PasswordEncoder.class);
        AuthenticationManager authManager = mock(AuthenticationManager.class);
        JwtTokenProvider tokenProvider = mock(JwtTokenProvider.class);

        User user = User.builder().id(1L).email("test@example.com")
                .password("encoded").roles(Set.of()).build();

        when(userRepo.findByEmail("test@example.com")).thenReturn(Optional.of(user));
        when(tokenProvider.createToken(user)).thenReturn("jwt-token");

        AuthServiceImpl service = new AuthServiceImpl(
                userRepo, roleRepo, encoder, authManager, tokenProvider);

        AuthRequest req = new AuthRequest();
        req.setEmail("test@example.com");
        req.setPassword("password");

        assertNotNull(service.login(req).getToken());
    }
}
