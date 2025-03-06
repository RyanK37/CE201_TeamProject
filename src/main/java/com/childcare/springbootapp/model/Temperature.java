package com.childcare.springbootapp.model;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Entity
@Table(name = "temperature") //
public class Temperature {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private double temperature; //38.5 (Celsius or Fahrenheit)
    private LocalDate date;
    private LocalTime time;// Timestamp when temperature was recorded

    @ManyToOne
    @JoinColumn(name = "child_id", nullable = false)
    private Child child;


    public void setId(Long id) {
        this.id = id;
    }
    public Long getId() {
        return id;
    }

    public void setTemperature(double temperature) {
        this.temperature = temperature;
    }
    public double getTemperature() {
        return temperature;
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