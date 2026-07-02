package com.itinerarytravel.repository;

import com.itinerarytravel.model.Notification;
import com.itinerarytravel.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface NotificationRepository
        extends JpaRepository<Notification,Long> {

    List<Notification> findByUser(
            User user);

}