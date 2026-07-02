package com.itinerarytravel.service;

import java.math.BigDecimal;

public interface BudgetService {

    BigDecimal calculateTotalExpense(
            Long itineraryId);

}