package com.childcare.springbootapp.repository;

import com.childcare.springbootapp.model.Growth;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface GrowthRepository extends JpaRepository<Growth, Long> {
    List<Growth> findAllByChildId(Long childID);
    List<Growth> findByChildIdAndDateBetween(Long childID, LocalDate startDate, LocalDate endDate);
    List<Growth> findByChildIdOrderByDateAsc(Long childId);
}
