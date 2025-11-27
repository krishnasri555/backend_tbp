package com.travelbooking.model;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonFormat;
import java.time.LocalDate;

@Entity
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String destination;

    @JsonFormat(pattern = "yyyy-MM-dd") // Ensures correct parsing from JSON
    
    private LocalDate travelDate;

    private String paymentMode;

    // Constructors
    public Booking() {}

    public Booking(String destination, LocalDate travelDate, String paymentMode) {
        this.destination = destination;
        this.travelDate = travelDate;
        this.paymentMode = paymentMode;
    }

    // Getters
    public Long getId() {
        return id;
    }

    public String getDestination() {
        return destination;
    }

    public LocalDate getTravelDate() {
        return travelDate;
    }

    public String getPaymentMode() {
        return paymentMode;
    }

    // Setters
    public void setId(Long id) {
        this.id = id;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    public void setTravelDate(LocalDate travelDate) {
        this.travelDate = travelDate;
    }

    public void setPaymentMode(String paymentMode) {
        this.paymentMode = paymentMode;
    }
}
