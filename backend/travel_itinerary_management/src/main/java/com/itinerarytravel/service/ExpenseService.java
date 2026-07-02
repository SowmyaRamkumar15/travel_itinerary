package com.itinerarytravel.service;

import com.itinerarytravel.model.Expense;
import java.util.List;
import java.util.Optional;

public interface ExpenseService {

    Expense save(Expense expense);

    List<Expense> getAll();

    Optional<Expense> getById(Long id);

    void delete(Long id);

}