package com.childcare.springbootapp.repository;

import com.childcare.springbootapp.model.Child;
import com.childcare.springbootapp.model.Sleep;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface SleepRepository extends JpaRepository<Sleep, Long> {
//    List<Sleep> findBySleepDate(LocalDate date);
    List<Sleep> findAllByChildId(Long childId);
}
