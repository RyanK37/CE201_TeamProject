package com.childcare.springbootapp.service;

import com.childcare.springbootapp.model.MedicationPlan;
import com.childcare.springbootapp.repository.MedicationPlanRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MedicationPlanService {

    @Autowired
    private MedicationPlanRepository medicationPlanRepository;

    // Save a medication plan
    public void saveMedicationPlan(MedicationPlan medicationPlan) {
        medicationPlanRepository.save(medicationPlan);
    }

    // Get all medication plans for a child
    public List<MedicationPlan> getMedicationPlansByChildId(Long childId) {
        return medicationPlanRepository.findByChildId(childId);
    }
}
