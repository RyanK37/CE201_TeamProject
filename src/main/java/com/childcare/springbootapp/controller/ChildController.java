package com.childcare.springbootapp.controller;

import com.childcare.springbootapp.model.Child;
import com.childcare.springbootapp.model.User;
import com.childcare.springbootapp.service.ChildService;
import com.childcare.springbootapp.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@Controller
public class ChildController {

    @Autowired
    private ChildService childService;

    @Autowired
    private UserService userService;


    @GetMapping("/children")
    public String viewChildren(@RequestParam Long userId, Model model) {
        User user = userService.findById(userId).orElse(null);

        if (user == null) {
            model.addAttribute("message", "You are new here! Click below to add your first child.");
            model.addAttribute("children", null);
            model.addAttribute("username", null);
        } else {
            List<Child> children = childService.findChildrenByUserId(user.getId());

            if (children.isEmpty()) {
                model.addAttribute("message", "You don't have any children yet. Click below to add one.");
            } else {
                model.addAttribute("message", null);
            }
            model.addAttribute("children", children);
            model.addAttribute("username", user.getUsername());
        }
        model.addAttribute("userId", userId);
        return "children";
    }

    //===========================================================================

    @GetMapping("/children/add")
    public String showAddChildForm(@RequestParam Long userId, Model model) {
        User user = userService.findById(userId).orElse(null);

        if (user == null) {
            model.addAttribute("error", "User not found.");
            return "error";
        }

        model.addAttribute("userId", userId);
        model.addAttribute("child", new Child());
        return "addchild";
    }

    //---------------------------------------------------------------------------

    @PostMapping("/children/add")
    public String addChild(@RequestParam Long userId, @ModelAttribute Child child, @RequestParam String birthdate, Model model) {
        User user = userService.findById(userId).orElse(null);
        if (user == null) {
            model.addAttribute("error", "User not found. Cannot add a child.");
            return "error";
        }

        LocalDate parsedDate = LocalDate.parse(birthdate);
        child.setDateofbirth(parsedDate);
        childService.saveChild(child, user.getId());
        return "redirect:/children?userId=" + user.getId();
    }

    //==============================================================================

    @GetMapping("/children/childinfo")
    public String showchild(@RequestParam("Id") Long id, Model model) {
        Child child = childService.getChild(id);
        model.addAttribute("child", child);
        return "childinfo";
    }
}
