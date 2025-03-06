package com.childcare.springbootapp.repository;

import com.childcare.springbootapp.model.Medication;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public interface MedicationRepository extends JpaRepository<Medication, Long> {
    List<Medication> findAllByChildId(Long childId);
    List<Medication> findAllByMedicationTypeAndChildId(String medicationType, Long childId);
    List<Medication> findAllByInfectionTypeAndChildId(String infectionType, Long childId);
    List<Medication> findAllByChildIdAndDateBetween(Long childId, LocalDate start, LocalDate end);
    List<Medication> findAllByChildIdAndMedicationTypeAndDateBetween(Long childId,String medicationType, LocalDate start, LocalDate end);
    List<Medication> findAllByChildIdAndInfectionTypeAndDateBetween(Long childId, String infectionType, LocalDate start, LocalDate end);
    List<Medication> findAllByChildIdAndInfectionTypeAndMedicationTypeAndDateBetween(Long childId, String infectionType, String medicationType, LocalDate start, LocalDate end);
    List<Medication> findAllByChildIdAndInfectionTypeAndMedicationType(Long child_id, String infectionType, String medicationType);
    List<Medication> findAllByChildIdAndDate(Long childId, LocalDate date);
}
