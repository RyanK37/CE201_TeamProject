package com.childcare.springbootapp.repository;

import com.childcare.springbootapp.model.DiaperChange;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;


public interface DiaperChangeRepository extends JpaRepository<DiaperChange, Long> {

    List<DiaperChange> findAllByChildId(Long childId);
    List<DiaperChange> findByChildIdAndDate(Long childId, LocalDate date);
    List<DiaperChange> findByChildIdAndDateBetween(Long childId, LocalDate start, LocalDate end);
    List<DiaperChange> findByChildIdAndType(Long childId, String type);
    List<DiaperChange> findByChildIdAndDateBetweenAndType(Long child_id, LocalDate date, LocalDate date2, String type);
}
