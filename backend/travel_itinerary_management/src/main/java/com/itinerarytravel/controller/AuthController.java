package com.itinerarytravel.controller;

import com.itinerarytravel.model.User;
import com.itinerarytravel.security.AuthenticationService;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthenticationService service;

    @PostMapping("/register")
    public String register(
            @RequestBody User user){

        return service.register(user);
    }

    @PostMapping("/login")
    public String login(
            @RequestParam String email,
            @RequestParam String password){

        return service.authenticate(
                email,
                password);
    }
}