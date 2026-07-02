package com.itinerarytravel.service;

import com.itinerarytravel.model.Notification;
import java.util.List;

public interface NotificationService {

    Notification save(Notification notification);

    List<Notification> getAll();

}