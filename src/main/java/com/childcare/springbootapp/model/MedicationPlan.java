package com.childcare.springbootapp.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "medication_plan") // Defines the table name in the database
public class MedicationPlan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Auto-incremented primary key
    private Long id;

    private String medicationType; // Name of the medication (e.g., "Antibiotic")
    private double amount; // Dosage amount (e.g., 5 ml)
    private LocalDateTime startDate; // Start date of the medication plan
    private LocalDateTime endDate; // End date of the medication plan
    private int frequency; // Number of times the medication is taken per day (e.g., 3 times a day)
    private int intervalHours; // Interval between doses in hours (e.g., every 8 hours)

    @ManyToOne
    @JoinColumn(name = "child_id", nullable = false) // Foreign key linking to the child entity
    private Child child;

    public MedicationPlan() { } // Default constructor for JPA

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getMedicationType() {
        return medicationType;
    }

    public void setMedicationType(String medicationType) {
        this.medicationType = medicationType;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public LocalDateTime getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDateTime startDate) {
        this.startDate = startDate;
    }

    public LocalDateTime getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDateTime endDate) {
        this.endDate = endDate;
    }

    public int getFrequency() {
        return frequency;
    }

    public void setFrequency(int frequency) {
        this.frequency = frequency;
    }

    public int getIntervalHours() {
        return intervalHours;
    }

    public void setIntervalHours(int intervalHours) {
        this.intervalHours = intervalHours;
    }

    public Child getChild() {
        return child;
    }

    public void setChild(Child child) {
        this.child = child;
    }
}
