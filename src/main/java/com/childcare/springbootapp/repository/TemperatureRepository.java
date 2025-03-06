package com.childcare.springbootapp.repository;

import com.childcare.springbootapp.model.Temperature;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface TemperatureRepository extends JpaRepository<Temperature, Long> {
    List<Temperature> findAllByChildId(Long childId);
    List<Temperature> findAllByChildIdAndDateBetween(Long childId, LocalDate start, LocalDate end);
    List<Temperature> findAllByChildIdAndDate(Long childId, LocalDate date);

}
