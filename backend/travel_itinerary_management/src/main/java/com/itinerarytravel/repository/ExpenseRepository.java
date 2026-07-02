package com.itinerarytravel.repository;

import com.itinerarytravel.model.Expense;
import com.itinerarytravel.model.Itinerary;
import com.itinerarytravel.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ExpenseRepository
        extends JpaRepository<Expense,Long> {

    List<Expense> findByUser(User user);

    List<Expense> findByItinerary(
            Itinerary itinerary);

}