package com.childcare.springbootapp.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "medication") // ✅ Explicit table name
public class Medication {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String medicationType; // Example: "Ibuprofen"
    private String infectionType; // Example: "Cough"
    private double amount; // Example: 5 ml
    private LocalDateTime dateTime; // Date and time of medication intake

    @ManyToOne
    @JoinColumn(name = "child_id", nullable = false)
    private Child child;

    public Medication() { }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getMedicationType() { return medicationType; }
    public void setMedicationType(String medicationType) { this.medicationType = medicationType; }

    public String getInfectionType() { return infectionType; }
    public void setInfectionType(String infectionType) { this.infectionType = infectionType; }

    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }

    public LocalDateTime getDateTime() { return dateTime; }
    public void setDateTime(LocalDateTime dateTime) { this.dateTime = dateTime; }

    public Child getChild() { return child; }
    public void setChild(Child child) { this.child = child; }
}
