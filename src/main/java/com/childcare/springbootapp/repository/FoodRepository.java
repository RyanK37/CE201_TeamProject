package com.childcare.springbootapp.repository;

import com.childcare.springbootapp.model.Food;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface FoodRepository extends JpaRepository<Food, Long> {
    List<Food> findAllByChildId(Long childId);
    List<Food> findByChildIdAndDateBetween(Long childId, LocalDate startDate, LocalDate endDate);
    List<Food> findByChildIdAndType(Long childId, String type);
    List<Food> findByChildIdAndDateBetweenAndType(Long childId, LocalDate startDate, LocalDate endDate, String type);
    List<Food> findAllByChildIdAndDate(Long childId, LocalDate date);
}
