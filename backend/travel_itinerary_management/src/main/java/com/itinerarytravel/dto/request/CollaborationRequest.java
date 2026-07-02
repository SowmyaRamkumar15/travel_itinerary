package com.itinerarytravel.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class CollaborationRequest {

    @NotNull(message = "Itinerary ID is required")
    private Long itineraryId;

    @NotBlank(message = "Collaborator email is required")
    private String collaboratorEmail;

    @NotBlank(message = "Permission is required")
    private String permission;

    public CollaborationRequest() {
    }

    public Long getItineraryId() {
        return itineraryId;
    }

    public void setItineraryId(Long itineraryId) {
        this.itineraryId = itineraryId;
    }

    public String getCollaboratorEmail() {
        return collaboratorEmail;
    }

    public void setCollaboratorEmail(String collaboratorEmail) {
        this.collaboratorEmail = collaboratorEmail;
    }

    public String getPermission() {
        return permission;
    }

    public void setPermission(String permission) {
        this.permission = permission;
    }
}