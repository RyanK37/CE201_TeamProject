package com.childcare.springbootapp.service;

import com.childcare.springbootapp.model.Child;
import com.childcare.springbootapp.model.Medication;
import com.childcare.springbootapp.repository.ChildRepository;
import com.childcare.springbootapp.repository.MedicationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class MedicationService {

    @Autowired
    private MedicationRepository medicationRepository;

    @Autowired
    private ChildRepository childRepository;

    // Save medication record
    public void saveMedication(Medication medication, Long childId) {
        Child child = childRepository.findById(childId).orElseThrow(() -> new RuntimeException("Child not found"));
        medication.setChild(child);
        medicationRepository.save(medication);
    }

    // Get all medications for a child
    public List<Medication> getMedicationsByChildId(Long childId) {
        return medicationRepository.findAllByChildId(childId);
    }

    public List<Medication> findAllByMedicationTypeAndChildId(String type,Long childId) {
        return medicationRepository.findAllByMedicationTypeAndChildId(type, childId);
    }

    public List<Medication> findAllByInfectionTypeAndChildId(String infectionType, Long childId) {
        return medicationRepository.findAllByInfectionTypeAndChildId(infectionType, childId);
    }

    public List<Medication> findAllByChildIdAndInfectionTypeAndMedicationType(Long childId,String infectionType,String medicationType) {
        return medicationRepository.findAllByChildIdAndInfectionTypeAndMedicationType(childId, infectionType, medicationType);
    }

    public List<Medication> findAllByChildIdAndDateBetween(Long childId, LocalDate start, LocalDate end) {
        return medicationRepository.findAllByChildIdAndDateBetween(childId, start, end);
    }

    public List<Medication> findAllByChildIdAndMedicationTypeAndDateBetween(Long childId, String medicationType, LocalDate start, LocalDate end) {
        return medicationRepository.findAllByChildIdAndMedicationTypeAndDateBetween(childId, medicationType, start, end);
    }

    public List<Medication> findAllByChildIdAndInfectionTypeAndDateBetween(Long childId, String infectionType, LocalDate start, LocalDate end) {
        return medicationRepository.findAllByChildIdAndInfectionTypeAndDateBetween(childId, infectionType, start, end);
    }

    public List<Medication> findAllByChildIdAndInfectionTypeAndMedicationTypeAndDateBetween(Long childId, String infectionType, String medicationType, LocalDate start, LocalDate end) {
        return medicationRepository.findAllByChildIdAndInfectionTypeAndMedicationTypeAndDateBetween(childId, infectionType, medicationType, start, end);
    }

    public List<Medication> findAllByChildIdAndDate(Long childId, LocalDate date) {
        return medicationRepository.findAllByChildIdAndDate(childId, date);
    }

    public void deleteMedication(Long id) {
        medicationRepository.deleteById(id);
    }

}
