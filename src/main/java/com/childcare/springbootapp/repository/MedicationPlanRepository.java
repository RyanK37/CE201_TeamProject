package com.childcare.springbootapp.repository;

import com.childcare.springbootapp.model.Medication;
import com.childcare.springbootapp.model.MedicationPlan;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public interface MedicationPlanRepository extends JpaRepository<MedicationPlan, Long> {
    List<MedicationPlan> findAllByChildId(Long childId);
    List<MedicationPlan> findAllByMedicationTypeAndChildId(String medicationType, Long childId);
    List<MedicationPlan> findAllByChildIdAndInfectionType(Long childId, String infectionType);
    List<MedicationPlan> findAllByChildIdAndStartDateBetween(Long childId, LocalDate start, LocalDate end);
    List<MedicationPlan> findAllByChildIdAndMedicationTypeAndStartDateBetween(Long childId, String medicationType, LocalDate start, LocalDate end);
    List<MedicationPlan> findAllByChildIdAndInfectionTypeAndStartDateBetween(Long childId, String infectionType, LocalDate start, LocalDate end);
    List<MedicationPlan> findAllByChildIdAndInfectionTypeAndMedicationTypeAndStartDateBetween(Long childId, String infectionType, String medicationType, LocalDate start, LocalDate end);
    List<MedicationPlan> findAllByChildIdAndInfectionTypeAndMedicationType(Long childId, String infectionType, String medicationType);
}
