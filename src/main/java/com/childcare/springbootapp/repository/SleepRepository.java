package com.childcare.springbootapp.repository;

import com.childcare.springbootapp.model.Child;
import com.childcare.springbootapp.model.Sleep;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public interface SleepRepository extends JpaRepository<Sleep, Long> {
    List<Sleep> findByChildIdAndStartTimeBetween(Long childID, LocalDateTime startDate, LocalDateTime endDate);
    List<Sleep> findAllByChildId(Long childId);;
}
