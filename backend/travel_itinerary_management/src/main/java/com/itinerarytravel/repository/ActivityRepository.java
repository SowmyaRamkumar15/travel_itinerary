package com.itinerarytravel.repository;

import com.itinerarytravel.model.Activity;
import com.itinerarytravel.model.Destination;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ActivityRepository
        extends JpaRepository<Activity,Long> {

    List<Activity> findByDestination(
            Destination destination);

}