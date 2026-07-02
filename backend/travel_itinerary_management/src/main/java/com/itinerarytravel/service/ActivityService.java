package com.itinerarytravel.service;

import com.itinerarytravel.model.Activity;
import java.util.List;
import java.util.Optional;

public interface ActivityService {

    Activity save(Activity activity);

    List<Activity> getAll();

    Optional<Activity> getById(Long id);

    void delete(Long id);

}