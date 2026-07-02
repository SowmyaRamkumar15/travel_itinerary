package com.itinerarytravel.service.impl;

import com.itinerarytravel.model.Destination;
import com.itinerarytravel.repository.DestinationRepository;
import com.itinerarytravel.service.DestinationService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DestinationServiceImpl
implements DestinationService{

    @Autowired
    private DestinationRepository repository;

    @Override
    public Destination save(
            Destination destination){

        return repository.save(destination);
    }

    @Override
    public List<Destination> getAll(){

        return repository.findAll();
    }

    @Override
    public Optional<Destination> getById(
            Long id){

        return repository.findById(id);
    }

    @Override
    public void delete(Long id){

        repository.deleteById(id);
    }
}