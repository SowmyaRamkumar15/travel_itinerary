package com.itinerarytravel.service.impl;

import com.itinerarytravel.model.Expense;
import com.itinerarytravel.repository.ExpenseRepository;
import com.itinerarytravel.service.BudgetService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class BudgetServiceImpl
implements BudgetService{

    @Autowired
    private ExpenseRepository repository;

    @Override
    public BigDecimal calculateTotalExpense(
            Long itineraryId){

        return repository.findAll()
                .stream()
                .filter(e ->
                e.getItinerary()
                .getId()
                .equals(itineraryId))

                .map(Expense::getAmount)

                .reduce(
                BigDecimal.ZERO,
                BigDecimal::add);
    }

}