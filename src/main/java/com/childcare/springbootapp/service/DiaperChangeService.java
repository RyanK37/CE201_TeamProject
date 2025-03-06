package com.childcare.springbootapp.service;

import com.childcare.springbootapp.model.DiaperChange;
import com.childcare.springbootapp.model.Child;
import com.childcare.springbootapp.repository.DiaperChangeRepository;
import com.childcare.springbootapp.repository.ChildRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class DiaperChangeService {
    @Autowired
    private DiaperChangeRepository diaperChangeRepository;

    @Autowired
    private ChildRepository childRepository;

//    public void saveDiaperChange(DiaperChange diaperChange, Long childId) {
//        Child child = childRepository.findById(childId)
//                .orElseThrow(() -> new RuntimeException("Child not found"));
//
//        diaperChange.setChild(child);
//
//        diaperChangeRepository.save(diaperChange);
//    }
//
//    public List<DiaperChange> getAllDiaperChangesByChildId(Long childId) {
//        return diaperChangeRepository.findAllByChildId(childId);
//    }
//
//    public List<DiaperChange> getDiaperChangesByDateRange(LocalDateTime start, LocalDateTime end, Long childId) {
//        return diaperChangeRepository.findByTimestampBetweenAndChildId(start, end, childId);
//    }
//
//    public Map<String, Long> getDiaperChangeCountByType(Long childId) {
//        List<DiaperChange> diaperChanges = diaperChangeRepository.findAllByChildId(childId);
//
//        // Group by type and count occurrences
//        return diaperChanges.stream()
//                .collect(Collectors.groupingBy(DiaperChange::getType, Collectors.counting()));
//    }
//
//    public Map<LocalDateTime, Long> getDailyDiaperChangeCounts(Long childId) {
//        List<DiaperChange> diaperChanges = diaperChangeRepository.findAllByChildId(childId);
//
//        // Group by date and count occurrences
//        return diaperChanges.stream()
//                .collect(Collectors.groupingBy(
//                        diaperChange -> diaperChange.getTimestamp().toLocalDate().atStartOfDay(),
//                        Collectors.counting()
//                ));
//    }

    public void saveDiaperChange(DiaperChange diaperChange, Long childId) {
        Child child = childRepository.findById(childId).orElseThrow(() -> new RuntimeException("Child not found"));
        diaperChange.setChild(child);
        diaperChangeRepository.save(diaperChange);
    }

    public List<DiaperChange> getAllDiaperChangeByChildId(Long childId) {
        return diaperChangeRepository.findAllByChildId(childId);
    }

    public List<DiaperChange> getAllDiaperChangeByChildIdAndDate(Long childId, LocalDate date) {
        return diaperChangeRepository.findByChildIdAndDate(childId, date);
    }

    public List<DiaperChange> getAllDiaperChangeByChildIdAndDateBetween(Long childId, LocalDate startDate, LocalDate endDate) {
        return diaperChangeRepository.findByChildIdAndDateBetween(childId, startDate, endDate);
    }

    public List<DiaperChange> filter_date_type(Long childId, String type, LocalDate startDate, LocalDate endDate) {
        return diaperChangeRepository.findByChildIdAndDateBetweenAndType(childId, startDate, endDate, type);
    }

    public void deleteDiaperChange(Long diaperId) {
        diaperChangeRepository.deleteById(diaperId);
    }
}
