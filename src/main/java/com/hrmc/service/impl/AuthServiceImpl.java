package com.hrmc.service.impl;

import com.hrmc.dto.request.LoginRequest;
import com.hrmc.dto.request.RegisterRequest;
import com.hrmc.dto.response.AuthResponse;
import com.hrmc.entity.Role;
import com.hrmc.entity.User;
import com.hrmc.enums.RoleType;
import com.hrmc.exception.DuplicateResourceException;
import com.hrmc.exception.ResourceNotFoundException;
import com.hrmc.repository.RoleRepository;
import com.hrmc.repository.UserRepository;
import com.hrmc.security.CustomUserDetails;
import com.hrmc.security.JwtService;
import com.hrmc.service.AuthService;

import lombok.RequiredArgsConstructor;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.stereotype.Service;
import org.springframework.security.crypto.password.PasswordEncoder;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private static final Logger logger =
            LoggerFactory.getLogger(AuthServiceImpl.class);

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;

    @Override
    public AuthResponse register(RegisterRequest request) {

        logger.info("Registering user with username: {}", request.getUsername());

        if (userRepository.existsByUsername(request.getUsername())) {
            logger.warn("Duplicate username registration attempt: {}", request.getUsername());
            throw new DuplicateResourceException("Username already exists");
        }

        if (userRepository.existsByEmail(request.getEmail())) {
            logger.warn("Duplicate email registration attempt: {}", request.getEmail());
            throw new DuplicateResourceException("Email already exists");
        }

        Role role = roleRepository.findByRoleName(
                RoleType.valueOf(request.getRole().toUpperCase())
        ).orElseThrow(() -> {
            logger.error("Role not found: {}", request.getRole());
            return new ResourceNotFoundException("Role not found");
        });

        User user = User.builder()
                .username(request.getUsername())
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .role(role)
                .build();

        userRepository.save(user);

        logger.info("User registered successfully: {}", user.getUsername());

        String token = jwtService.generateToken(
                new CustomUserDetails(user)
        );

        return new AuthResponse(
                token,
                user.getUsername(),
                user.getRole().getRoleName().name()
        );
    }

    @Override
    public AuthResponse login(LoginRequest request) {

        logger.info("Login attempt for username: {}", request.getUsername());

        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getUsername(),
                        request.getPassword()
                )
        );

        User user = userRepository.findByUsername(request.getUsername())
                .orElseThrow(() -> {
                    logger.error("User not found: {}", request.getUsername());
                    return new ResourceNotFoundException("User not found");
                });

        String token = jwtService.generateToken(
                new CustomUserDetails(user)
        );

        logger.info("Login successful for username: {}", user.getUsername());

        return new AuthResponse(
                token,
                user.getUsername(),
                user.getRole().getRoleName().name()
        );
    }
}