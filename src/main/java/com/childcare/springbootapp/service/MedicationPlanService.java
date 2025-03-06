package com.childcare.springbootapp.service;

import com.childcare.springbootapp.model.MedicationPlan;
import com.childcare.springbootapp.repository.MedicationPlanRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Service class for handling medication plans.
 * Provides business logic and interacts with the repository layer.
 */
@Service
public class MedicationPlanService {

    @Autowired
    private MedicationPlanRepository medicationPlanRepository; // Repository for database operations

    /**
     * Saves a new medication plan to the database.
     */
    public void saveMedicationPlan(MedicationPlan medicationPlan) {
        medicationPlanRepository.save(medicationPlan);
    }

    /**
     * Retrieves all medication plans for a specific child.
     */
    public List<MedicationPlan> getMedicationPlansByChildId(Long childId) {
        return medicationPlanRepository.findByChildId(childId);
    }
}
