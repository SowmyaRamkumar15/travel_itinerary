package com.itinerarytravel.service.impl;

import com.itinerarytravel.model.TravelDocument;
import com.itinerarytravel.repository.TravelDocumentRepository;
import com.itinerarytravel.service.TravelDocumentService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TravelDocumentServiceImpl
implements TravelDocumentService{

    @Autowired
    private TravelDocumentRepository repository;

    @Override
    public TravelDocument save(
            TravelDocument travelDocument){

        return repository.save(travelDocument);
    }

    @Override
    public List<TravelDocument> getAll(){

        return repository.findAll();
    }

}