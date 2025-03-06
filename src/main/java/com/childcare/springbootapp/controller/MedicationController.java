package com.childcare.springbootapp.controller;

import com.childcare.springbootapp.model.Medication;
import com.childcare.springbootapp.service.MedicationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/medication")
public class MedicationController {

    @Autowired
    private MedicationService medicationService; // Service layer to handle medication records

    /**
     * Adds a new medication record.
     * Expects medication details in the request body.
     */
    @PostMapping("/add")
    public String addMedication(@RequestBody Medication medication) {
        medicationService.saveMedication(medication);
        return "Medication record added successfully!";
    }

    /**
     * Retrieves all medication records for a specific child.
     */
    @GetMapping("/child/{childId}")
    public List<Medication> getMedicationsByChild(@PathVariable Long childId) {
        return medicationService.getMedicationsByChildId(childId);
    }
}
