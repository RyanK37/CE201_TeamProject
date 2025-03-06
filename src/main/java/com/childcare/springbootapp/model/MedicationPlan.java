package com.childcare.springbootapp.model;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Entity
@Table(name = "medication_plan") // ✅ Explicit table name
public class MedicationPlan {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String medicationType;
    private String infectionType;
    private double amount; // Example: 5 ml
    private LocalDate startDate; // Start date of medication plan
    private LocalDate endDate; // End date of medication plan
    private int frequency; // Example: 3 times a day
    private int intervalHours; // Example: Every 8 hours
    private LocalDate nextDosageDate;
    private LocalTime nextDosageTime;

    @ManyToOne
    @JoinColumn(name = "child_id", nullable = false) // ✅ Foreign key reference
    private Child child;

    public void setId(Long id) {
        this.id = id;
    }
    public Long getId() {
        return id;
    }

    public void setMedicationType(String medicationType) {
        this.medicationType = medicationType;
    }
    public String getMedicationType() {
        return medicationType;
    }

    public void setInfectionType(String infectionType) {
        this.infectionType = infectionType;
    }
    public String getInfectionType() {
        return infectionType;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }
    public double getAmount() {
        return amount;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }
    public LocalDate getStartDate() {
        return startDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }
    public LocalDate getEndDate() {
        return endDate;
    }

    public void setFrequency(int frequency) {
        this.frequency = frequency;
    }
    public int getFrequency() {
        return frequency;
    }

    public void setIntervalHours(int intervalHours) {
        this.intervalHours = intervalHours;
    }
    public int getIntervalHours() {
        return intervalHours;
    }

    public void setNextDosageDate(LocalDate nextDosageDate) {
        this.nextDosageDate = nextDosageDate;
    }
    public LocalDate getNextDosageDate() {
        return nextDosageDate;
    }

    public void setNextDosageTime(LocalTime nextDosageTime) {
        this.nextDosageTime = nextDosageTime;
    }

    public LocalTime getNextDosageTime() {
        return nextDosageTime;
    }

    public void setChild(Child child) {
        this.child = child;
    }
    public Child getChild() {
        return child;
    }
}
