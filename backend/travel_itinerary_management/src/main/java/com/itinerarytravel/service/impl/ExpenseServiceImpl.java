package com.itinerarytravel.service.impl;

import com.itinerarytravel.model.Expense;
import com.itinerarytravel.repository.ExpenseRepository;
import com.itinerarytravel.service.ExpenseService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ExpenseServiceImpl
implements ExpenseService{

    @Autowired
    private ExpenseRepository repository;

    @Override
    public Expense save(
            Expense expense){

        return repository.save(expense);
    }

    @Override
    public List<Expense> getAll(){

        return repository.findAll();
    }

    @Override
    public Optional<Expense> getById(
            Long id){

        return repository.findById(id);
    }

    @Override
    public void delete(Long id){

        repository.deleteById(id);
    }
}