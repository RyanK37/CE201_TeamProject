package com.childcare.springbootapp.repository;

import com.childcare.springbootapp.model.DiaperChange;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDateTime;
import java.util.List;

public interface DiaperChangeRepository extends JpaRepository<DiaperChange, Long> {

    List<DiaperChange> findAllByChildId(Long childId);

    List<DiaperChange> findByTimestampBetweenAndChildId(LocalDateTime start, LocalDateTime end, Long childId);
}
