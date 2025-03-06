package com.childcare.springbootapp.repository;

import com.childcare.springbootapp.model.Medication;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDateTime;
import java.util.List;

/**
 * Repository interface for Medication entity.
 * Extends JpaRepository to provide built-in CRUD operations.
 */
public interface MedicationRepository extends JpaRepository<Medication, Long> {

    /**
     * Retrieves all medication records for a specific child.
     */
    List<Medication> findByChildId(Long childId);

    /**
     * Retrieves medication records for a child within a specified date range.
     */
    List<Medication> findByDateTimeBetweenAndChildId(LocalDateTime start, LocalDateTime end, Long childId);
}
