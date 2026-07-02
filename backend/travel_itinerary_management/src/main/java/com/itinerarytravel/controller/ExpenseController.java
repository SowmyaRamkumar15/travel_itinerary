package com.itinerarytravel.controller;

import com.itinerarytravel.model.Expense;
import com.itinerarytravel.service.ExpenseService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/expenses")
public class ExpenseController {

    @Autowired
    private ExpenseService service;

    @PostMapping
    public Expense save(
            @RequestBody Expense expense){

        return service.save(expense);
    }

    @GetMapping
    public List<Expense> getAll(){

        return service.getAll();
    }

}