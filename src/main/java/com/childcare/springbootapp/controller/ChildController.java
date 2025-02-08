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

        LocalDate parsedDate = LocalDate.parse(birthdate);
        child.setDateofbirth(parsedDate);
        childService.saveChild(child, user.getId());
        return "redirect:/children?userId=" + user.getId();
    }

    //==============================================================================

    @GetMapping("/children/childinfo")
    public String showChild(@RequestParam("Id") Long id, Model model) {
        Child child = childService.getChild(id);
        model.addAttribute("child", child);
        model.addAttribute("childId", child.getId());
        return "childinfo";
    }

    @GetMapping("/children/childinfo/{childId}/food")
    public String showFood(@PathVariable Long childId, Model model) {
        List<Food> all_food = foodService.getAllFoodsByChildId(childId);
        model.addAttribute("all_food", all_food);
        model.addAttribute("childId", childId); // Ensure childId is available in the form
        return "food";
    }

//    @GetMapping("/children/childinfo/{childId}/addfood")
//    public String showAddFood(@PathVariable Long childId, Model model) {
//        return "addfood";
//    }

    @PostMapping("/children/childinfo/addfood")
    public String showFoodInfo(@RequestParam Long childId, @ModelAttribute Food food, Model model) {
        foodService.saveFood(food, childId);
        return "redirect:/children/childinfo/" + childId + "/food";
    }


}
