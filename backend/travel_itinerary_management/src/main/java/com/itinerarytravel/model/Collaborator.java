package com.itinerarytravel.model;

import com.itinerarytravel.enums.PermissionLevel;
import jakarta.persistence.*;

@Entity
public class Collaborator {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String collaboratorEmail;

    @Enumerated(EnumType.STRING)
    private PermissionLevel permissionLevel;

    @ManyToOne
    @JoinColumn(name="itinerary_id")
    private Itinerary itinerary;

    // Getters and Setters

    public Long getId(){ return id; }

    public void setId(Long id){
        this.id=id;
    }

    public String getCollaboratorEmail(){
        return collaboratorEmail;
    }

    public void setCollaboratorEmail(
            String collaboratorEmail){
        this.collaboratorEmail=collaboratorEmail;
    }

    public PermissionLevel getPermissionLevel(){
        return permissionLevel;
    }

    public void setPermissionLevel(
            PermissionLevel permissionLevel){
        this.permissionLevel=permissionLevel;
    }

    public Itinerary getItinerary(){
        return itinerary;
    }

    public void setItinerary(Itinerary itinerary){
        this.itinerary=itinerary;
    }
}