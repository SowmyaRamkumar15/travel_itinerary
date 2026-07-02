package com.itinerarytravel.security;

import com.itinerarytravel.model.User;
import com.itinerarytravel.repository.UserRepository;
import lombok.RequiredArgsConstructor;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthenticationService {

    private final UserRepository repository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;

    // Register user
    public String register(User request){

        request.setPasswordHash(
                passwordEncoder.encode(
                        request.getPasswordHash()));

        repository.save(request);

        return jwtService.generateToken(
                org.springframework.security
                .core.userdetails.User
                .builder()
                .username(request.getEmail())
                .password(request.getPasswordHash())
                .authorities(
                        request.getRole().name())
                .build());
    }

    // Login user
    public String authenticate(
            String email,
            String password){

        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        email,
                        password
                ));

        User user = repository
                .findByEmail(email)
                .orElseThrow();

        return jwtService.generateToken(
                org.springframework.security
                .core.userdetails.User
                .builder()
                .username(user.getEmail())
                .password(user.getPasswordHash())
                .authorities(
                        user.getRole().name())
                .build());
    }

}