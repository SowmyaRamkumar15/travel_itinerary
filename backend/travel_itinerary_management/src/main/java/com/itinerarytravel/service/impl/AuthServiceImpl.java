package com.itinerarytravel.service.impl;

import com.itinerarytravel.service.AuthService;
import org.springframework.stereotype.Service;

@Service
public class AuthServiceImpl
implements AuthService{

    @Override
    public String login(
            String email,
            String password){

        return "JWT TOKEN";
    }

}