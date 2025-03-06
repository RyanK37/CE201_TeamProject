package com.childcare.springbootapp.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "medication") // Defines the table name in the database
public class Medication {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Auto-incremented primary key
    private Long id;

    private String medicationType; // Name of the medication (e.g., "Ibuprofen")
    private String infectionType; // Type of illness it is used for (e.g., "Cough")
    private double amount; // Dosage amount (e.g., 5 ml)
    private LocalDateTime dateTime; // Date and time the medication was given

    @ManyToOne
    @JoinColumn(name = "child_id", nullable = false) // Foreign key linking to the child entity
    private Child child;

    public Medication() { } // Default constructor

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
