package com.childcare.springbootapp.controller;

import com.childcare.springbootapp.model.MedicationPlan;
import com.childcare.springbootapp.service.MedicationPlanService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/medication-plan")
public class MedicationPlanController {

    @Autowired
    private MedicationPlanService medicationPlanService; // Service layer to handle medication plans

    /**
     * Adds a new medication plan.
     * Expects medication plan details in the request body.
     */
    @PostMapping("/add")
    public String addMedicationPlan(@RequestBody MedicationPlan medicationPlan) {
        medicationPlanService.saveMedicationPlan(medicationPlan);
        return "Medication plan added successfully!";
    }

    /**
     * Retrieves all medication plans for a specific child.
     */
    @GetMapping("/child/{childId}")
    public List<MedicationPlan> getMedicationPlansByChild(@PathVariable Long childId) {
        return medicationPlanService.getMedicationPlansByChildId(childId);
    }
}
