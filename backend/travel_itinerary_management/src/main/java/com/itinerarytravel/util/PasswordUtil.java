package com.itinerarytravel.util;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class PasswordUtil {

    private static final BCryptPasswordEncoder
            encoder =
            new BCryptPasswordEncoder();

    public static String encrypt(
            String password){

        return encoder.encode(password);

    }

    public static boolean matches(
            String password,
            String hash){

        return encoder.matches(
                password,
                hash);

    }

}