package com.childcare.springbootapp.controller;

import com.childcare.springbootapp.model.Child;
import com.childcare.springbootapp.model.Growth;

import com.childcare.springbootapp.service.ChildService;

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
    private ChildService childService;

    @Autowired
    private GrowthService growthService;

    @GetMapping("/children/child_info/{childId}/growth")
    public String child_info(@PathVariable Long childId, Model model) {
        List<Growth> all_growth_data = growthService.getAllGrowthDataByChildId(childId);
        model.addAttribute("all_growth_data", all_growth_data);
        model.addAttribute("child_id", childId);
        return "growth";
    }

    @PostMapping("/children/child_info/child/growth/add_growth")
    public String addChild(@RequestParam Long child_id, Model model, @ModelAttribute Growth growth) {
        growthService.saveGrowth(growth, child_id);
        return "redirect:/children/child_info/" + child_id + "/growth";
    }

    @PostMapping("/children/child_info/child/growth/filter_growth")
    public String filterGrowth(@RequestParam Long child_id, @RequestParam LocalDate start_date, @RequestParam LocalDate end_date, RedirectAttributes redirectAttributes) {
        List<Growth> filter_growth_data = growthService.filterByDate(child_id, start_date, end_date);
        System.out.println(filter_growth_data.size());
        redirectAttributes.addFlashAttribute("filter_growth_data", filter_growth_data);
        return "redirect:/children/child_info/" + child_id + "/growth";

    }

}
