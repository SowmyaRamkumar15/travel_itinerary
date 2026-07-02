package com.itinerarytravel.util;

import java.math.BigDecimal;

public class CurrencyConverter {

    private CurrencyConverter() {
    }

    public static BigDecimal convert(
            BigDecimal amount,
            double rate) {

        return amount.multiply(
                BigDecimal.valueOf(rate));

    }

}