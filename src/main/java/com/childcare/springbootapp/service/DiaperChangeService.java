package com.childcare.springbootapp.service;

import com.childcare.springbootapp.model.DiaperChange;
import com.childcare.springbootapp.model.Child;
import com.childcare.springbootapp.repository.DiaperChangeRepository;
import com.childcare.springbootapp.repository.ChildRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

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

    public void saveDiaperChange(DiaperChange diaperChange, Long childId) {
        Child child = childRepository.findById(childId)
                .orElseThrow(() -> new RuntimeException("Child not found"));

        diaperChange.setChild(child);

        diaperChangeRepository.save(diaperChange);
    }

    public List<DiaperChange> getAllDiaperChangesByChildId(Long childId) {
        return diaperChangeRepository.findAllByChildId(childId);
    }

    public List<DiaperChange> getDiaperChangesByDateRange(LocalDateTime start, LocalDateTime end, Long childId) {
        return diaperChangeRepository.findByTimestampBetweenAndChildId(start, end, childId);
    }

    public Map<String, Long> getDiaperChangeCountByType(Long childId) {
        List<DiaperChange> diaperChanges = diaperChangeRepository.findAllByChildId(childId);

        return diaperChanges.stream()
                .collect(Collectors.groupingBy(DiaperChange::getType, Collectors.counting()));
    }

    public Map<LocalDateTime, Long> getDailyDiaperChangeCounts(Long childId) {
        List<DiaperChange> diaperChanges = diaperChangeRepository.findAllByChildId(childId);

        return diaperChanges.stream()
                .collect(Collectors.groupingBy(
                        diaperChange -> diaperChange.getTimestamp().toLocalDate().atStartOfDay(),
                        Collectors.counting()
                ));
    }

    public boolean deleteDiaperChangeById(Long id) {
        if (diaperChangeRepository.existsById(id)) { // Check if the record exists
            diaperChangeRepository.deleteById(id); // Delete the record
            return true;
        }
        return false; // Return false if the record does not exist
    }

}
