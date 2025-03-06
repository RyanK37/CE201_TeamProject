package com.childcare.springbootapp.controller;

import com.childcare.springbootapp.model.Growth;

import com.childcare.springbootapp.service.GrowthService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;


import java.time.LocalDate;
import java.util.List;

@Controller
public class GrowthController {

    @Autowired
    private GrowthService growthService;

    @GetMapping("/children/child_info/{childId}/growth")
    public String growth(@PathVariable Long childId, Model model) {
        List<Growth> all_growth_data = growthService.getAllGrowthDataByChildId(childId);
        model.addAttribute("all_growth_data", all_growth_data);
        model.addAttribute("child_id", childId);
        return "growth";
    }

    @PostMapping("/children/child_info/child/growth/add_growth")
    public String addGrowth(@RequestParam Long child_id, @ModelAttribute Growth growth) {
        growthService.saveGrowth(growth, child_id);
        return "redirect:/children/child_info/" + child_id + "/growth";
    }

    @GetMapping("/children/child_info/child/growth/filter_growth")
    @ResponseBody
    public List<Growth> filterGrowth(@RequestParam Long child_id, @RequestParam LocalDate start_date, @RequestParam LocalDate end_date) {
        List<Growth> filter_growth_data = growthService.filterByDate(child_id, start_date, end_date);
        System.out.println(filter_growth_data.size());
        return filter_growth_data;
    }

    @PostMapping("/children/child_info/growth/delete_growth")
    public String deleteGrowth(@RequestParam Long growth_id, @RequestParam Long child_id) {
        growthService.deleteGrowth(growth_id);
        return "redirect:/children/child_info/" + child_id + "/growth";
    }
}
