package com.childcare.springbootapp.model;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Entity
@Table(name = "medication") // ✅ Explicit table name
public class Medication {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String medicationType; // Example: "Ibuprofen"
    private String infectionType; // Example: "Cough"
    private double amount; // Example: 5 ml
    private LocalDate date; // Date and time of medication intake
    private LocalTime time;

    @ManyToOne
    @JoinColumn(name = "child_id", nullable = false)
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

    public void setDate(LocalDate date) {
        this.date = date;
    }
    public LocalDate getDate() {
        return date;
    }

    public void setTime(LocalTime time) {
        this.time = time;
    }
    public LocalTime getTime() {
        return time;
    }

    public void setChild(Child child) {
        this.child = child;
    }
    public Child getChild() {
        return child;
    }
}
