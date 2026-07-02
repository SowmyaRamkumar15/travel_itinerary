package com.itinerarytravel.service.impl;

import com.itinerarytravel.model.Notification;
import com.itinerarytravel.repository.NotificationRepository;
import com.itinerarytravel.service.NotificationService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class NotificationServiceImpl
implements NotificationService{

    @Autowired
    private NotificationRepository repository;

    @Override
    public Notification save(
            Notification notification){

        return repository.save(notification);
    }

    @Override
    public List<Notification> getAll(){

        return repository.findAll();
    }
}