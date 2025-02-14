package com.childcare.springbootapp.controller;

import com.childcare.springbootapp.model.Child;
import com.childcare.springbootapp.model.Food;
import com.childcare.springbootapp.model.User;
import com.childcare.springbootapp.service.ChildService;
import com.childcare.springbootapp.service.FoodService;
import com.childcare.springbootapp.service.UserService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;


import java.time.LocalDate;
import java.util.List;

@Controller
public class ChildController {

    @Autowired
    private ChildService childService;

    @Autowired
    private UserService userService;

    @Autowired
    private FoodService foodService;

    @GetMapping("/children")
    public String viewChildren(HttpSession session,Model model) {
        User user = (User) session.getAttribute("loggedInUser");

        List<Child> children = childService.findChildrenByUserId(user.getId());

        if (children.isEmpty()) {
            model.addAttribute("message", "You don't have any children yet. Click below to add one.");
        } else {
            model.addAttribute("message", null);
        }
        model.addAttribute("children", children);
        model.addAttribute("username", user.getUsername());
        model.addAttribute("userId", user.getId());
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

        LocalDate date = LocalDate.parse(birthdate);
        child.setDateofbirth(date);
        childService.saveChild(child, user.getId());
        return "redirect:/children?userId=" + user.getId();
    }

    //==============================================================================

    @GetMapping("/children/childinfo")
    public String showChild(@RequestParam("Id") Long id, Model model) {
        Child child = childService.getChild(id);
        model.addAttribute("child", child);
        return "childinfo";
    }

    @PostMapping("/children/childinfo/delete")
    public String deleteChild(@RequestParam Long childId) {
        Child child = childService.getChild(childId);
        User user = child.getUser();
        System.out.println(user);
        if (user != null) {
            childService.deleteChild(childId);  // Perform the deletion
            return "redirect:/children?userId=" + user.getId();  // Redirect to the children page
        }
        return "redirect:/error";  // Redirect to error page if user not found
    }


    //==============================================================================

    @GetMapping("/children/childinfo/{childId}/food")
    public String showFood(@PathVariable Long childId, Model model) {
        List<Food> all_food = foodService.getAllFoodsByChildId(childId);
        model.addAttribute("all_food", all_food);
        model.addAttribute("childId", childId);
        return "food";
    }

    @PostMapping("/children/childinfo/food/filterFoodByDate")
    public String showFilterFood(@RequestParam Long childId, @RequestParam LocalDate start_date, @RequestParam LocalDate end_date, RedirectAttributes redirect) {
        List<Food> filter_food = foodService.getAllFoodsByDate(childId, start_date, end_date);
        int total_amount = foodService.totalAmount(filter_food);
        redirect.addFlashAttribute("total_amount", total_amount);
        redirect.addFlashAttribute("filter_food_by_date", filter_food);
        redirect.addFlashAttribute("childId", childId );
        return "redirect:/children/childinfo/" + childId + "/food";
    }


    @PostMapping("/children/childinfo/food/filterFoodByType")
    public String showFilterFood(@RequestParam Long childId, @RequestParam String filtertype, RedirectAttributes redirect ) {
        List<Food> filter_food = foodService.getAllFoodsByType(childId, filtertype);
        int total_amount = foodService.totalAmount(filter_food);
        redirect.addFlashAttribute("total_amount", total_amount);
        redirect.addFlashAttribute("filter_food_by_type", filter_food);
        redirect.addFlashAttribute("childId", childId );
        System.out.println("filter_food_by_type: " + filter_food.size());
        return "redirect:/children/childinfo/" + childId + "/food";
    }

    @PostMapping("/children/childinfo/food/addfood")
    public String showFoodInfo(@RequestParam Long childId, @ModelAttribute Food food, Model model) {
        foodService.saveFood(food, childId);
        return "redirect:/children/childinfo/" + childId + "/food";
    }

    //==============================================================================



}
