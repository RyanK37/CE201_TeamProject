package com.childcare.springbootapp.repository;

import com.childcare.springbootapp.model.DiaperChange;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDateTime;
import java.util.List;

/**
 * Repository interface for DiaperChange entity.
 * Extends JpaRepository to provide built-in CRUD operations.
 */
public interface DiaperChangeRepository extends JpaRepository<DiaperChange, Long> {

    /**
     * Retrieves all diaper change records for a specific child.
     */
    List<DiaperChange> findAllByChildId(Long childId);

    /**
     * Retrieves diaper change records for a specific child within a given date range.
     */
    List<DiaperChange> findByTimestampBetweenAndChildId(LocalDateTime start, LocalDateTime end, Long childId);
}
