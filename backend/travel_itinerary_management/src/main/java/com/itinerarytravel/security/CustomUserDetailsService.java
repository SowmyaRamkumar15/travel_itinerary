package com.itinerarytravel.security;

import com.itinerarytravel.model.User;
import com.itinerarytravel.repository.UserRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.*;

import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailsService
implements UserDetailsService{

    @Autowired
    private UserRepository repository;

    @Override
    public UserDetails loadUserByUsername(
            String email)
            throws UsernameNotFoundException {

        User user=
                repository.findByEmail(email)
                .orElseThrow(
                ()->new
                UsernameNotFoundException(
                "User not found"));

        return org.springframework.security
                .core.userdetails.User
                .builder()

                .username(user.getEmail())

                .password(
                        user.getPasswordHash())

                .authorities(
                        user.getRole().name())

                .build();

    }

}