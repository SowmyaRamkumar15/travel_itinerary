package com.itinerarytravel.repository;

import com.itinerarytravel.model.Session;
import com.itinerarytravel.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SessionRepository
        extends JpaRepository<Session,Long> {

    List<Session> findByUser(
            User user);

    List<Session> findByActive(
            Boolean active);

}