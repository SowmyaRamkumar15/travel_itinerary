package com.itinerarytravel.util;

import java.util.UUID;

public class AppUtils {

    private AppUtils() {
    }

    public static String generateReference() {

        return UUID.randomUUID()
                .toString();

    }

    public static boolean isNull(
            Object object) {

        return object == null;

    }

    public static boolean isEmpty(
            String value) {

        return value == null
                || value.trim().isEmpty();

    }

}