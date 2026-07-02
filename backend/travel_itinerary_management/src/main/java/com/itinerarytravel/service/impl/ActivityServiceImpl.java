package com.itinerarytravel.service.impl;

import com.itinerarytravel.model.Activity;
import com.itinerarytravel.repository.ActivityRepository;
import com.itinerarytravel.service.ActivityService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ActivityServiceImpl
implements ActivityService{

    @Autowired
    private ActivityRepository repository;

    @Override
    public Activity save(Activity activity){

        return repository.save(activity);
    }

    @Override
    public List<Activity> getAll(){

        return repository.findAll();
    }

    @Override
    public Optional<Activity> getById(
            Long id){

        return repository.findById(id);
    }

    @Override
    public void delete(Long id){

        repository.deleteById(id);
    }
}