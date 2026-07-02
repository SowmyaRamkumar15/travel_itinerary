package com.itinerarytravel.mapper;

import com.itinerarytravel.dto.request.ExpenseRequest;
import com.itinerarytravel.dto.response.ExpenseResponse;
import com.itinerarytravel.enums.ExpenseCategory;
import com.itinerarytravel.enums.PaymentMethod;
import com.itinerarytravel.model.Expense;

public class ExpenseMapper {

    private ExpenseMapper() {
    }

    public static Expense toEntity(ExpenseRequest request) {

        Expense expense = new Expense();

        expense.setTitle(request.getTitle());

        expense.setAmount(request.getAmount());

        expense.setCategory(
                ExpenseCategory.valueOf(
                        request.getCategory().toUpperCase()));

        expense.setPaymentMethod(
                PaymentMethod.valueOf(
                        request.getPaymentMethod().toUpperCase()));

        expense.setDescription(
                request.getDescription());

        return expense;
    }

    public static ExpenseResponse toResponse(Expense expense) {

        ExpenseResponse response = new ExpenseResponse();

        response.setId(expense.getId());

        response.setTitle(expense.getTitle());

        response.setAmount(expense.getAmount());

        response.setCategory(
                expense.getCategory().name());

        response.setPaymentMethod(
                expense.getPaymentMethod().name());

        response.setCurrency(
                expense.getCurrency());

        response.setExpenseDate(
                expense.getExpenseDate());

        response.setDescription(
                expense.getDescription());

        return response;
    }
}