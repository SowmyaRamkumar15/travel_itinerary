package com.itinerarytravel.controller;

import com.itinerarytravel.service.BudgetService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;

@RestController
@RequestMapping("/api/budget")
public class BudgetController {

    @Autowired
    private BudgetService service;

    @GetMapping("/{itineraryId}")
    public BigDecimal calculateBudget(
            @PathVariable Long itineraryId){

        return service.calculateTotalExpense(
                itineraryId);
    }

}