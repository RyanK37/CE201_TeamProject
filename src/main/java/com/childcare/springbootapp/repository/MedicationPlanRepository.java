package com.childcare.springbootapp.repository;

import com.childcare.springbootapp.model.MedicationPlan;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDateTime;
import java.util.List;

/**
 * Repository interface for MedicationPlan entity.
 * Extends JpaRepository to provide built-in CRUD operations.
 */
public interface MedicationPlanRepository extends JpaRepository<MedicationPlan, Long> {

    /**
     * Retrieves all medication plans for a specific child.
     */
    List<MedicationPlan> findByChildId(Long childId);

    /**
     * Retrieves active medication plans for a child where the end date is in the future.
     */
    List<MedicationPlan> findByChildIdAndEndDateAfter(Long childId, LocalDateTime currentDate);

    /**
     * Retrieves medication plans for a specific child that started within a given date range.
     */
    List<MedicationPlan> findByStartDateBetweenAndChildId(LocalDateTime start, LocalDateTime end, Long childId);
}
