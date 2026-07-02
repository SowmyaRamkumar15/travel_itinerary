package com.itinerarytravel.model;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
public class TravelDocument {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String documentName;

    private String documentType;

    private String documentNumber;

    private LocalDate issueDate;

    private LocalDate expiryDate;

    private String issuingCountry;

    @ManyToOne
    @JoinColumn(name="user_id")
    private User user;

    // Getters and Setters

    public Long getId(){ return id; }

    public void setId(Long id){
        this.id=id;
    }

    public String getDocumentName(){
        return documentName;
    }

    public void setDocumentName(
            String documentName){
        this.documentName=documentName;
    }

    public String getDocumentType(){
        return documentType;
    }

    public void setDocumentType(
            String documentType){
        this.documentType=documentType;
    }

    public String getDocumentNumber(){
        return documentNumber;
    }

    public void setDocumentNumber(
            String documentNumber){
        this.documentNumber=documentNumber;
    }

    public LocalDate getIssueDate(){
        return issueDate;
    }

    public void setIssueDate(
            LocalDate issueDate){
        this.issueDate=issueDate;
    }

    public LocalDate getExpiryDate(){
        return expiryDate;
    }

    public void setExpiryDate(
            LocalDate expiryDate){
        this.expiryDate=expiryDate;
    }

    public String getIssuingCountry(){
        return issuingCountry;
    }

    public void setIssuingCountry(
            String issuingCountry){
        this.issuingCountry=issuingCountry;
    }

    public User getUser(){
        return user;
    }

    public void setUser(User user){
        this.user=user;
    }
}