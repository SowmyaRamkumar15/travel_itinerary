package com.itinerarytravel.service;

import com.itinerarytravel.model.TravelDocument;
import java.util.List;

public interface TravelDocumentService {

    TravelDocument save(
            TravelDocument travelDocument);

    List<TravelDocument> getAll();

}