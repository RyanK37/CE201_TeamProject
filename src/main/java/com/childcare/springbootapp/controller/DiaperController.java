package com.childcare.springbootapp.controller;

import com.childcare.springbootapp.model.DiaperChange;
import com.childcare.springbootapp.service.DiaperChangeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Controller
public class DiaperController {

    @Autowired
    private DiaperChangeService diaperChangeService;

//    @PostMapping("/add")
//    public String addDiaperChange(@RequestBody DiaperChange diaperChange, @RequestParam Long childId) {
//        diaperChangeService.saveDiaperChange(diaperChange, childId);
//        return "Diaper change added successfully!";
//    }
//
//    @GetMapping("/child/{childId}")
//    public List<DiaperChange> getDiaperChangesByChild(@PathVariable Long childId) {
//        return diaperChangeService.getAllDiaperChangesByChildId(childId);
//    }
//
//    @GetMapping("/date-range")
//    public List<DiaperChange> getDiaperChangesByDateRange(
//            @RequestParam LocalDateTime start,
//            @RequestParam LocalDateTime end,
//            @RequestParam Long childId
//    ) {
//        return diaperChangeService.getDiaperChangesByDateRange(start, end, childId);
//    }
//    @GetMapping("/stats/type/{childId}")
//    public Map<String, Long> getDiaperChangeCountByType(@PathVariable Long childId) {
//        return diaperChangeService.getDiaperChangeCountByType(childId);
//    }
//
//    @GetMapping("/stats/daily/{childId}")
//    public Map<LocalDateTime, Long> getDailyDiaperChangeCounts(@PathVariable Long childId) {
//        return diaperChangeService.getDailyDiaperChangeCounts(childId);
//    }

    @GetMapping("/children/child_info/{childId}/diaper")
    public String diaper_change(@PathVariable Long childId, Model model) {
        model.addAttribute("child_id", childId);
        return "diaperchange";
    }

    @PostMapping("/children/child_info/child/diaper/add_diaper")
    public String add_diaper(@ModelAttribute DiaperChange diaperChange, Long childId) {
        diaperChangeService.saveDiaperChange(diaperChange, childId);
        return "redirect:/children/child_info/" + childId + "/diaper";
    }

    @PostMapping("/children/child_info/child/diaper/delete")
    public String delete_diaper(@RequestParam Long childId, @RequestParam Long diaper_id) {
        diaperChangeService.deleteDiaperChange(diaper_id);
        return "redirect:/children/child_info/" + childId + "/diaper";
    }

    @GetMapping("/children/child_info/child/diaper/filter_date_type")
    @ResponseBody
    public List<DiaperChange> filer_date_type(@RequestParam Long childId, @RequestParam String type, @RequestParam LocalDate start, @RequestParam LocalDate end) {
        if (type.equals("All")) {
            return diaperChangeService.getAllDiaperChangeByChildIdAndDateBetween(childId, start, end);
        }
        return diaperChangeService.filter_date_type(childId, type, start, end);
    }

}
