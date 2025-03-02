package com.childcare.springbootapp.service;

import com.childcare.springbootapp.model.Medication;
import com.childcare.springbootapp.repository.MedicationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MedicationService {

    @Autowired
    private MedicationRepository medicationRepository;

    // Save medication record
    public void saveMedication(Medication medication) {
        medicationRepository.save(medication);
    }

    // Get all medications for a child
    public List<Medication> getMedicationsByChildId(Long childId) {
        return medicationRepository.findByChildId(childId);
    }

    public List<Medication> getAllMedicationDataByChildId(Long childId) {
        return medicationRepository.findByChildId(childId);
    }
}
