package com.childcare.springbootapp.service;

import com.childcare.springbootapp.model.Medication;
import com.childcare.springbootapp.repository.MedicationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Service class for handling medication records.
 * Provides business logic and interacts with the repository layer.
 */
@Service
public class MedicationService {

    @Autowired
    private MedicationRepository medicationRepository; // Repository for database operations

    /**
     * Saves a new medication record to the database.
     */
    public void saveMedication(Medication medication) {
        medicationRepository.save(medication);
    }

    /**
     * Retrieves all medication records for a specific child.
     */
    public List<Medication> getMedicationsByChildId(Long childId) {
        return medicationRepository.findByChildId(childId);
    }

    /**
     * Retrieves all medication data for a specific child.
     * This method duplicates getMedicationsByChildId and can be removed if unnecessary.
     */
    public List<Medication> getAllMedicationDataByChildId(Long childId) {
        return medicationRepository.findByChildId(childId);
    }
}
