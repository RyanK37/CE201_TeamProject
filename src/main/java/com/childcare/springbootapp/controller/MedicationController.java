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
    private MedicationService medicationService;

    // Add a medication record
    @PostMapping("/add")
    public String addMedication(@RequestBody Medication medication) {
        medicationService.saveMedication(medication);
        return "Medication record added successfully!";
    }

    // Get all medications for a specific child
    @GetMapping("/child/{childId}")
    public List<Medication> getMedicationsByChild(@PathVariable Long childId) {
        return medicationService.getMedicationsByChildId(childId);
    }
}
