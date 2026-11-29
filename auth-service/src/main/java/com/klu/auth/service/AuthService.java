package com.klu.auth.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.beans.factory.annotation.Value;

import com.klu.auth.dto.AuthResponse;
import com.klu.auth.dto.LoginRequest;
import com.klu.auth.dto.RegisterRequest;
import com.klu.auth.entity.User;
import com.klu.auth.repository.UserRepository;
import com.klu.auth.security.JwtService;

@Service
public class AuthService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final boolean allowAdminRegistration;

    public AuthService(UserRepository userRepository, PasswordEncoder passwordEncoder, JwtService jwtService,
            @Value("${security.registration.allow-admin:false}") boolean allowAdminRegistration) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
        this.allowAdminRegistration = allowAdminRegistration;
    }

    @Transactional
    public AuthResponse register(RegisterRequest request) {
        if (userRepository.existsByUsername(request.username()) || userRepository.existsByEmail(request.email())) {
            throw new IllegalArgumentException("Username or email already exists");
        }
        User user = new User();
        user.setUsername(request.username());
        user.setPassword(passwordEncoder.encode(request.password()));
        user.setEmail(request.email());
        String requestedRole = request.role() == null ? "STUDENT" : request.role().toUpperCase();
        user.setRole("ADMIN".equals(requestedRole) && allowAdminRegistration ? "ADMIN" : "STUDENT");
        User saved = userRepository.save(user);
        return tokenResponse(saved);
    }

    public AuthResponse login(LoginRequest request) {
        User user = userRepository.findByUsername(request.username())
                .orElseThrow(() -> new IllegalArgumentException("Invalid username or password"));
        if (!passwordEncoder.matches(request.password(), user.getPassword())) {
            throw new IllegalArgumentException("Invalid username or password");
        }
        return tokenResponse(user);
    }

    private AuthResponse tokenResponse(User user) {
        return new AuthResponse(jwtService.generateToken(user.getId(), user.getUsername(), user.getRole()),
                user.getId(), user.getUsername(), user.getRole());
    }
}
