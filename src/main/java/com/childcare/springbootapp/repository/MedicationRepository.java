package com.childcare.springbootapp.repository;

import com.childcare.springbootapp.model.Medication;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDateTime;
import java.util.List;

public interface MedicationRepository extends JpaRepository<Medication, Long> {
    List<Medication> findByChildId(Long childId);

    List<Medication> findByDateTimeBetweenAndChildId(LocalDateTime start, LocalDateTime end, Long childId);
}
