package com.childcare.springbootapp.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "diaper_change") // Defines the table name in the database
public class DiaperChange {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Auto-incremented primary key
    private Long id;

    private String type; // Type of diaper change (e.g., Wet, Soiled, Mixed, Dry)
    private LocalDateTime timestamp; // Time when the diaper change was recorded

    @ManyToOne
    @JoinColumn(name = "child_id", nullable = false) // Foreign key linking to the child entity
    private Child child;

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

    public Child getChild() {
        return child;
    }

    public void setChild(Child child) {
        this.child = child;
    }
}
