package com.childcare.springbootapp.controller;

import com.childcare.springbootapp.model.Sleep;
import com.childcare.springbootapp.service.SleepService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.LocalDateTime;
import java.util.List;

@Controller
public class SleepController {

    @Autowired
    private SleepService sleepService;

    @GetMapping("/children/child_info/{childId}/sleep")
    public String Sleep(@PathVariable Long childId, Model model) {
        List <Sleep> sleep_data = sleepService.getAllSleeps(childId);
        model.addAttribute("sleep_data", sleep_data);
        model.addAttribute("child_id", childId);
        return "sleep";
    }


    @PostMapping("/children/child_info/child/sleep/add_sleep")
    public String addSleep(@RequestParam LocalDateTime start_time, @RequestParam LocalDateTime end_time, @RequestParam Long child_id) {
        Long time_period = Duration.between(start_time, end_time).toMinutes();

        Sleep sleep = new Sleep();
        sleep.setStartTime(start_time);
        sleep.setEndTime(end_time);
        sleep.setDuration(time_period);

        sleepService.saveSleep(sleep, child_id);
        return "redirect:/children/child_info/" + child_id + "/sleep";
    }

    @PostMapping("/children/child_info/child/sleep/search_sleep_date")
    public String searchSleepDate(@RequestParam Long child_id, @RequestParam LocalDate date, RedirectAttributes redirectAttributes) {
        LocalDateTime startOfDay = date.atStartOfDay();
        LocalDateTime endOfDay = date.atTime(23, 59, 59);
        List <Sleep> sleep_data = sleepService.getSleepByDate(child_id, startOfDay, endOfDay);
        redirectAttributes.addFlashAttribute("sleep_by_date", sleep_data);
        return "redirect:/children/child_info/" + child_id + "/sleep";
    }

    @GetMapping("/children/child_info/child/sleep/filter_sleep_date")
    @ResponseBody
    public List<Sleep> filterSleepDate(@RequestParam Long child_id, @RequestParam LocalDate start, @RequestParam LocalDate end) {
        LocalDateTime start_day  = start.atStartOfDay();
        LocalDateTime end_day  = end.atTime(23, 59, 59);
        System.out.println("asdfalkhellosleep");
        return sleepService.getSleepByDate(child_id, start_day, end_day);
    }

    @PostMapping("/children/child_info/child/sleep/delete")
    public String deleteSleep(@RequestParam Long sleep_id, @RequestParam Long child_id) {
        sleepService.deleteSleep(sleep_id);
        return "redirect:/children/child_info/" + child_id + "/sleep";
    }
}
