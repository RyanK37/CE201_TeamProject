package com.childcare.springbootapp.controller;

import com.childcare.springbootapp.model.User;
import com.childcare.springbootapp.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class UserController {

    @Autowired
    private UserService userService;


    @GetMapping("/")
    public String index() {
        return "index";
    }


    @GetMapping("/about")
    public String about() {
        return "about";
    }


    @GetMapping("/register")
    public String register(Model model) {
        model.addAttribute("user", new User());
        return "register";
    }


    @PostMapping("/register")
    public String registerUser(@ModelAttribute User user, Model model) {

        if (userService.findByUsername(user.getUsername()) != null) {
            model.addAttribute("message", "Username is already taken!");
            model.addAttribute("color", "red");
            return "register";
        }

        if (userService.findByEmail(user.getEmail()) != null) {
            model.addAttribute("message", "Email is already taken!");
            model.addAttribute("color", "red");
            return "register";
        }

        userService.saveUser(user);
        model.addAttribute("message", "Registration successful!");
        model.addAttribute("color", "green");
        return "redirect:/children?userId=" + user.getId();
    }


    @GetMapping("/signin")
    public String signin() {
        return "signin";
    }


    @PostMapping("/signin")
    public String loginUser(@RequestParam String username, @RequestParam String password, Model model) {
        User user = userService.findByUsername(username);
        if (user != null && user.getPassword().equals(password)) {
            model.addAttribute("message", "Login successful!");
            model.addAttribute("color", "green");
            return "redirect:/children?userId=" + user.getId();
        }
        model.addAttribute("message", "Invalid username or password");
        model.addAttribute("color", "red");
        return "signin";
    }


    @GetMapping("/tips")
    public String tips() {
        return "tips";
    }
}
