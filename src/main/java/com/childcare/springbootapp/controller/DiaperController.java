package com.childcare.springbootapp.controller;

import com.childcare.springbootapp.model.DiaperChange;
import com.childcare.springbootapp.service.DiaperChangeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/diaper-change")
public class DiaperController {

    @Autowired
    private DiaperChangeService diaperChangeService; // Service layer to handle logic for diaper changes

    /**
     * Adds a new diaper change record for a specific child.
     * Expects diaper change details in the request body and the child's ID as a request parameter.
     */
    @PostMapping("/add")
    public ResponseEntity<?> addDiaperChange(@RequestBody DiaperChange diaperChange, @RequestParam Long childId) {
        try {
            diaperChangeService.saveDiaperChange(diaperChange, childId);
            return ResponseEntity.ok("Diaper change added successfully!");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error: " + e.getMessage());
        }
    }

    /**
     * Deletes a diaper change record by its ID.
     * Returns 204 (No Content) if deletion is successful, or 404 (Not Found) if the record doesn't exist.
     */
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> deleteDiaperChange(@PathVariable Long id) {
        boolean isDeleted = diaperChangeService.deleteDiaperChangeById(id);

        return isDeleted ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }

    /**
     * Retrieves all diaper change records for a given child.
     */
    @GetMapping("/child/{childId}")
    public List<DiaperChange> getDiaperChangesByChild(@PathVariable Long childId) {
        return diaperChangeService.getAllDiaperChangesByChildId(childId);
    }

    /**
     * Retrieves diaper change records for a specific child within a given date range.
     */
    @GetMapping("/date-range")
    public List<DiaperChange> getDiaperChangesByDateRange(
            @RequestParam LocalDateTime start,
            @RequestParam LocalDateTime end,
            @RequestParam Long childId
    ) {
        return diaperChangeService.getDiaperChangesByDateRange(start, end, childId);
    }

    /**
     * Retrieves the count of diaper changes by type (e.g., wet, dirty) for a specific child.
     */
    @GetMapping("/stats/type/{childId}")
    public Map<String, Long> getDiaperChangeCountByType(@PathVariable Long childId) {
        return diaperChangeService.getDiaperChangeCountByType(childId);
    }

    /**
     * Retrieves the number of diaper changes per day for a specific child.
     */
    @GetMapping("/stats/daily/{childId}")
    public Map<LocalDateTime, Long> getDailyDiaperChangeCounts(@PathVariable Long childId) {
        return diaperChangeService.getDailyDiaperChangeCounts(childId);
    }
}
