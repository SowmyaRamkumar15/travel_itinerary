package com.itinerarytravel.service;

import com.itinerarytravel.model.Collaborator;

import java.util.List;
import java.util.Optional;

public interface CollaborationService {

    Collaborator save(
            Collaborator collaborator);

    List<Collaborator> getAll();

    Optional<Collaborator> getById(
            Long id);

    void delete(Long id);

}