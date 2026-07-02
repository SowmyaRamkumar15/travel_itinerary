package com.itinerarytravel.model;

import com.itinerarytravel.enums.ExpenseCategory;
import com.itinerarytravel.enums.PaymentMethod;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
public class Expense {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    private BigDecimal amount;

    private String currency = "USD";

    @Enumerated(EnumType.STRING)
    private ExpenseCategory category;

    @Enumerated(EnumType.STRING)
    private PaymentMethod paymentMethod;

    private LocalDateTime expenseDate = LocalDateTime.now();

    @Column(columnDefinition = "TEXT")
    private String description;

    // RELATIONS

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    @ManyToOne
    @JoinColumn(name = "itinerary_id")
    private Itinerary itinerary;

    // Getters and Setters

    public Long getId(){ return id; }
    public void setId(Long id){ this.id=id; }

    public String getTitle(){ return title; }
    public void setTitle(String title){ this.title=title; }

    public BigDecimal getAmount(){ return amount; }
    public void setAmount(BigDecimal amount){ this.amount=amount; }

    public String getCurrency(){ return currency; }
    public void setCurrency(String currency){ this.currency=currency; }

    public ExpenseCategory getCategory(){ return category; }
    public void setCategory(ExpenseCategory category){
        this.category=category;
    }

    public PaymentMethod getPaymentMethod(){
        return paymentMethod;
    }

    public void setPaymentMethod(PaymentMethod paymentMethod){
        this.paymentMethod=paymentMethod;
    }

    public LocalDateTime getExpenseDate(){
        return expenseDate;
    }

    public void setExpenseDate(LocalDateTime expenseDate){
        this.expenseDate=expenseDate;
    }

    public String getDescription(){
        return description;
    }

    public void setDescription(String description){
        this.description=description;
    }

    public User getUser(){ return user; }
    public void setUser(User user){ this.user=user; }

    public Itinerary getItinerary(){
        return itinerary;
    }

    public void setItinerary(Itinerary itinerary){
        this.itinerary=itinerary;
    }
}