package com.itinerarytravel.service.impl;

import com.itinerarytravel.model.Collaborator;
import com.itinerarytravel.repository.CollaboratorRepository;
import com.itinerarytravel.service.CollaborationService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CollaborationServiceImpl
implements CollaborationService{

    @Autowired
    private CollaboratorRepository repository;

    @Override
    public Collaborator save(
            Collaborator collaborator){

        return repository.save(
                collaborator);
    }

    @Override
    public List<Collaborator> getAll(){

        return repository.findAll();
    }

    @Override
    public Optional<Collaborator> getById(
            Long id){

        return repository.findById(id);
    }

    @Override
    public void delete(Long id){

        repository.deleteById(id);
    }

}