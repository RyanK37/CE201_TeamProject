package com.childcare.springbootapp.service;

import com.childcare.springbootapp.model.Child;
import com.childcare.springbootapp.model.MedicationPlan;
import com.childcare.springbootapp.repository.ChildRepository;
import com.childcare.springbootapp.repository.MedicationPlanRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class MedicationPlanService {

    @Autowired
    private MedicationPlanRepository medicationPlanRepository;

    @Autowired
    private ChildRepository childRepository;

    // Save a medication plan
    public void saveMedicationPlan(MedicationPlan medicationPlan, Long childId) {
        Child child = childRepository.findById(childId).orElseThrow(() -> new RuntimeException("Child not found"));
        medicationPlan.setChild(child);
        medicationPlanRepository.save(medicationPlan);
    }

    // Get all medication plans for a child
    public List<MedicationPlan> getMedicationPlansByChildId(Long childId) {
        return medicationPlanRepository.findAllByChildId(childId);
    }

    // Find all medication plans by medication type and child ID
    public List<MedicationPlan> findAllByMedicationTypeAndChildId(String medicationType, Long childId) {
        return medicationPlanRepository.findAllByMedicationTypeAndChildId(medicationType, childId);
    }

    // Find all medication plans for a child between specific start and end dates
    public List<MedicationPlan> findAllByChildIdAndStartDateBetween(Long childId, LocalDate start, LocalDate end) {
        return medicationPlanRepository.findAllByChildIdAndStartDateBetween(childId, start, end);
    }

    // Find all medication plans for a child by medication type and within a specific date range
    public List<MedicationPlan> findAllByChildIdAndMedicationTypeAndStartDateBetween(Long childId, String medicationType, LocalDate start, LocalDate end) {
        return medicationPlanRepository.findAllByChildIdAndMedicationTypeAndStartDateBetween(childId, medicationType, start, end);
    }

    // Find all medication plans for a child by infection type
    public List<MedicationPlan> findAllByChildIdAndInfectionType(Long childId, String infectionType) {
        return medicationPlanRepository.findAllByChildIdAndInfectionType(childId, infectionType);
    }

    // Find all medication plans for a child by infection type and within a specific date range
    public List<MedicationPlan> findAllByChildIdAndInfectionTypeAndStartDateBetween(Long childId, String infectionType, LocalDate start, LocalDate end) {
        return medicationPlanRepository.findAllByChildIdAndInfectionTypeAndStartDateBetween(childId, infectionType, start, end);
    }

    // Find all medication plans for a child by infection type, medication type, and within a specific date range
    public List<MedicationPlan> findAllByChildIdAndInfectionTypeAndMedicationTypeAndStartDateBetween(Long childId, String infectionType, String medicationType, LocalDate start, LocalDate end) {
        return medicationPlanRepository.findAllByChildIdAndInfectionTypeAndMedicationTypeAndStartDateBetween(childId, infectionType, medicationType, start, end);
    }

    // Find all medication plans for a child by infection type and medication type
    public List<MedicationPlan> findAllByChildIdAndInfectionTypeAndMedicationType(Long childId, String infectionType, String medicationType) {
        return medicationPlanRepository.findAllByChildIdAndInfectionTypeAndMedicationType(childId, infectionType, medicationType);
    }


    public void deleteMedicationPlan (Long id){
        medicationPlanRepository.deleteById(id);
    }
}
