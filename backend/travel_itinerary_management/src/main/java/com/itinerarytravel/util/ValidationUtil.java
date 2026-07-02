package com.itinerarytravel.util;

import java.util.regex.Pattern;

public class ValidationUtil {

    private ValidationUtil(){}

    public static boolean isEmail(
            String email){

        return Pattern.matches(

                "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$",

                email);

    }

    public static boolean isPhone(
            String phone){

        return Pattern.matches(

                "^[0-9]{10}$",

                phone);

    }

    public static boolean isPasswordStrong(
            String password){

        return password.length()>=8;

    }

}