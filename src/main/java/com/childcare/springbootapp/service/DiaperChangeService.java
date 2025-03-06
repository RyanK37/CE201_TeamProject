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

/**
 * Service class for handling diaper change records.
 * Provides business logic and interacts with the repository layer.
 */
@Service
public class DiaperChangeService {

    @Autowired
    private DiaperChangeRepository diaperChangeRepository; // Repository for diaper change operations

    @Autowired
    private ChildRepository childRepository; // Repository for child entity operations

    /**
     * Saves a new diaper change record for a specific child.
     */
    public void saveDiaperChange(DiaperChange diaperChange, Long childId) {
        Child child = childRepository.findById(childId)
                .orElseThrow(() -> new RuntimeException("Child not found")); // Validate child existence

        diaperChange.setChild(child); // Associate diaper change with the child
        diaperChangeRepository.save(diaperChange);
    }

    /**
     * Retrieves all diaper change records for a specific child.
     */
    public List<DiaperChange> getAllDiaperChangesByChildId(Long childId) {
        return diaperChangeRepository.findAllByChildId(childId);
    }

    /**
     * Retrieves diaper change records for a specific child within a given date range.
     */
    public List<DiaperChange> getDiaperChangesByDateRange(LocalDateTime start, LocalDateTime end, Long childId) {
        return diaperChangeRepository.findByTimestampBetweenAndChildId(start, end, childId);
    }

    /**
     * Retrieves the count of diaper changes by type (e.g., Wet, Soiled) for a specific child.
     */
    public Map<String, Long> getDiaperChangeCountByType(Long childId) {
        List<DiaperChange> diaperChanges = diaperChangeRepository.findAllByChildId(childId);

        return diaperChanges.stream()
                .collect(Collectors.groupingBy(DiaperChange::getType, Collectors.counting()));
    }

    /**
     * Retrieves the number of diaper changes per day for a specific child.
     */
    public Map<LocalDateTime, Long> getDailyDiaperChangeCounts(Long childId) {
        List<DiaperChange> diaperChanges = diaperChangeRepository.findAllByChildId(childId);

        return diaperChanges.stream()
                .collect(Collectors.groupingBy(
                        diaperChange -> diaperChange.getTimestamp().toLocalDate().atStartOfDay(),
                        Collectors.counting()
                ));
    }

    /**
     * Deletes a diaper change record by its ID.
     * Returns true if deletion is successful, false if the record does not exist.
     */
    public boolean deleteDiaperChangeById(Long id) {
        if (diaperChangeRepository.existsById(id)) { // Check if the record exists
            diaperChangeRepository.deleteById(id); // Delete the record
            return true;
        }
        return false; // Return false if the record does not exist
    }
}
