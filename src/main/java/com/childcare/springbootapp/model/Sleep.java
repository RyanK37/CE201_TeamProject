package com.childcare.springbootapp.model;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.*;
import java.time.LocalDateTime;


@Entity
@Table(name = "sleep")
public class Sleep {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private Long timePeriodHours;
    private Long timePeriodMinutes;

    @ManyToOne
    @JoinColumn(name = "childID", nullable = false)
    private Child child;

    public void setId(Long id) {
        this.id = id;
    }
    public Long getId() {
        return id;
    }

    public void setStartTime(LocalDateTime startTime) {
        this.startTime = startTime;
    }
    public LocalDateTime getStartTime() {
        return startTime;
    }

    public void setEndTime(LocalDateTime endTime) {
        this.endTime = endTime;
    }
    public LocalDateTime getEndTime() {
        return endTime;
    }

    public void setTimePeriodHours(Long timePeriodHours) {
        this.timePeriodHours = timePeriodHours;
    }
    public Long getTimePeriodHours() {
        return timePeriodHours;
    }

    public void setTimePeriodMinutes(Long timePeriodMinutes) {
        this.timePeriodMinutes = timePeriodMinutes;
    }
    public Long getTimePeriodMinutes() {
        return timePeriodMinutes;
    }

    public void setChild(Child child) {
        this.child = child;
    }
    public Child getChild() {
        return child;
    }
}
