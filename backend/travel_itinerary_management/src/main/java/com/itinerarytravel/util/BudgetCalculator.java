package com.itinerarytravel.util;

import java.math.BigDecimal;
import java.util.List;

public class BudgetCalculator {

    private BudgetCalculator(){}

    public static BigDecimal total(
            List<BigDecimal> expenses){

        BigDecimal total =
                BigDecimal.ZERO;

        for(BigDecimal value
                : expenses){

            total =
                    total.add(value);

        }

        return total;

    }

}