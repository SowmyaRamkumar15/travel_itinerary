package com.itinerarytravel.util;

public class EmailUtil {

    private EmailUtil() {
    }

    public static void sendEmail(
            String to,
            String subject,
            String message) {

        System.out.println(
                "Sending Email");

        System.out.println(
                "To : " + to);

        System.out.println(
                "Subject : " + subject);

        System.out.println(
                message);

    }

}