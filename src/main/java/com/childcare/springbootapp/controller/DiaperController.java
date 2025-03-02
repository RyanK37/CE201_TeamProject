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
    private DiaperChangeService diaperChangeService;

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

    // DELETE endpoint to delete a diaper change by ID
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> deleteDiaperChange(@PathVariable Long id) {
        boolean isDeleted = diaperChangeService.deleteDiaperChangeById(id); // Call a service to handle deletion

        if (isDeleted) {
            return ResponseEntity.noContent().build(); // Return HTTP 204 (No Content) if successful
        } else {
            return ResponseEntity.notFound().build(); // Return HTTP 404 (Not Found) if record doesn't exist
        }
    }


    @GetMapping("/child/{childId}")
    public List<DiaperChange> getDiaperChangesByChild(@PathVariable Long childId) {
        return diaperChangeService.getAllDiaperChangesByChildId(childId);
    }

    @GetMapping("/date-range")
    public List<DiaperChange> getDiaperChangesByDateRange(
            @RequestParam LocalDateTime start,
            @RequestParam LocalDateTime end,
            @RequestParam Long childId
    ) {
        return diaperChangeService.getDiaperChangesByDateRange(start, end, childId);
    }
    @GetMapping("/stats/type/{childId}")
    public Map<String, Long> getDiaperChangeCountByType(@PathVariable Long childId) {
        return diaperChangeService.getDiaperChangeCountByType(childId);
    }

    @GetMapping("/stats/daily/{childId}")
    public Map<LocalDateTime, Long> getDailyDiaperChangeCounts(@PathVariable Long childId) {
        return diaperChangeService.getDailyDiaperChangeCounts(childId);
    }



}