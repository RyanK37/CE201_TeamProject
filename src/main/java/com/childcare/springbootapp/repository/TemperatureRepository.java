package com.childcare.springbootapp.repository;

import com.childcare.springbootapp.model.Temperature;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface TemperatureRepository extends JpaRepository<Temperature, Long> {
    List<Temperature> findByChildId(Long childId);

    List<Temperature> findByDateTimeBetweenAndChildId(LocalDateTime start, LocalDateTime end, Long childId);

}
