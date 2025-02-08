package com.childcare.springbootapp.controller;

import com.childcare.springbootapp.model.DiaperChange;
import com.childcare.springbootapp.service.DiaperChangeService;
import org.springframework.beans.factory.annotation.Autowired;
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
    public String addDiaperChange(@RequestBody DiaperChange diaperChange, @RequestParam Long childId) {
        diaperChangeService.saveDiaperChange(diaperChange, childId);
        return "Diaper change added successfully!";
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
