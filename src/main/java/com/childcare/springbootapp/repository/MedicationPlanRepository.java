package com.childcare.springbootapp.repository;

import com.childcare.springbootapp.model.MedicationPlan;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDateTime;
import java.util.List;

public interface MedicationPlanRepository extends JpaRepository<MedicationPlan, Long> {
    List<MedicationPlan> findByChildId(Long childId);

    List<MedicationPlan> findByChildIdAndEndDateAfter(Long childId, LocalDateTime currentDate);

    List<MedicationPlan> findByStartDateBetweenAndChildId(LocalDateTime start, LocalDateTime end, Long childId);
}
