package com.childcare.springbootapp.controller;

import jakarta.servlet.http.HttpSession;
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
        return "register";
    }


    @PostMapping("/register")
    public String registerUser(@ModelAttribute User user, Model model, HttpSession session) {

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

        session.setAttribute("loggedInUser", user);
        userService.saveUser(user);
        return "redirect:/children";
    }


    @GetMapping("/signin")
    public String signin(@SessionAttribute(required = false) User loggedInUser) {
        if (loggedInUser != null) {
            return "redirect:/children";
        }
        return "signin";
    }


    @PostMapping("/signin")
    public String loginUser(@RequestParam String username, @RequestParam String password, Model model, HttpSession session) {
        User user = userService.findByUsername(username);
        if (user != null && user.getPassword().equals(password)) {
            session.setAttribute("loggedInUser", user);
            return "redirect:/children";
        }
        model.addAttribute("message", "Invalid username or password");
        model.addAttribute("color", "red");
        return "signin";
    }

    @GetMapping("/tips")
    public String tips() {
        return "tips";
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        User user = (User) session.getAttribute("loggedInUser");
        if (user != null) {
            session.removeAttribute("loggedInUser");
        }
        return "redirect:/";
    }
}
