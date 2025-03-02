package com.childcare.springbootapp.controller;

import com.childcare.springbootapp.model.*;
import com.childcare.springbootapp.service.ChildService;
import com.childcare.springbootapp.service.FoodService;
import com.childcare.springbootapp.service.UserService;
import com.childcare.springbootapp.service.MedicationService;
import com.childcare.springbootapp.service.DiaperChangeService;
import com.itextpdf.text.*;
import com.itextpdf.text.pdf.PdfWriter;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;


import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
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

    @Autowired
    private MedicationService MedicationService;

    @Autowired
    private DiaperChangeService diaperChangeService;  // Inject Diaper Service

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

    @GetMapping("/children/child_info")
    public String showChild(@RequestParam("Id") Long id, Model model) {
        Child child = childService.getChild(id);
        model.addAttribute("child", child);
        return "child_info";
    }

    @PostMapping("/children/child_info/delete")
    public String deleteChild(@RequestParam Long childId) {
        Child child = childService.getChild(childId);
        User user = child.getUser();
        if (user != null) {
            childService.deleteChild(childId);
            return "redirect:/children?userId=" + user.getId();
        }
        return "redirect:/error";
    }


    //==============================================================================

    @GetMapping("/children/child_info/{childId}/food")
    public String showFood(@PathVariable Long childId, Model model) {
        List<Food> all_food = foodService.getAllFoodsByChildId(childId);
        model.addAttribute("all_food", all_food);
        model.addAttribute("childId", childId);
        return "food";
    }

    @PostMapping("/children/child_info/food/filterFoodByDate")
    public String showFilterFood(@RequestParam Long childId, @RequestParam LocalDate start_date, @RequestParam LocalDate end_date, RedirectAttributes redirect) {
        List<Food> filter_food = foodService.getAllFoodsByDate(childId, start_date, end_date);
        int total_amount = foodService.totalAmount(filter_food);
        redirect.addFlashAttribute("total_amount", total_amount);
        redirect.addFlashAttribute("filter_food_by_date", filter_food);
        redirect.addFlashAttribute("childId", childId );
        return "redirect:/children/child_info/" + childId + "/food";
    }


    @PostMapping("/children/child_info/food/filterFoodByType")
    public String showFilterFood(@RequestParam Long childId, @RequestParam String filtertype, RedirectAttributes redirect ) {
        List<Food> filter_food = foodService.getAllFoodsByType(childId, filtertype);
        int total_amount = foodService.totalAmount(filter_food);
        redirect.addFlashAttribute("total_amount", total_amount);
        redirect.addFlashAttribute("filter_food_by_type", filter_food);
        redirect.addFlashAttribute("childId", childId );
        System.out.println(filter_food.size());
        return "redirect:/children/child_info/" + childId + "/food";
    }

    @PostMapping("/children/child_info/food/add_food")
    public String add_food(@RequestParam Long childId, @ModelAttribute Food food) {
        foodService.saveFood(food, childId);
        return "redirect:/children/child_info/" + childId + "/food";
    }

    @PostMapping("/children/child_info/food/delete_food")
    public String deleteFood(@RequestParam Long food_id, @RequestParam Long childId) {
        foodService.deleteFood(food_id);
        return "redirect:/children/child_info/" + childId + "/food";
    }

//    ==============================================================================

    @PostMapping("/testingPDF")
    public void generate_pdf(HttpServletResponse response) throws IOException, DocumentException {
        response.setContentType("application/pdf");
        response.setHeader("Content-Disposition", "attachment; filename=iTextHelloWorld.pdf");

        Document document = new Document();
        PdfWriter.getInstance(document, response.getOutputStream());

        document.open();
        Font font = FontFactory.getFont(FontFactory.COURIER, 16, BaseColor.BLACK);
        Chunk chunk = new Chunk("Hello World", font);
        Chunk chunk1 = new Chunk("Win Paing Hein", font);

        document.add(chunk);
        document.add(chunk1);
        document.close();
    }


    @GetMapping("/children/child_info/{childId}/medication")
    public String showMedicationPage(@PathVariable Long childId, Model model) {
        List<Medication> medications = MedicationService.getAllMedicationDataByChildId(childId);

        // Add the fetched data to the model
        model.addAttribute("medications", medications);
        model.addAttribute("childId", childId);

        return "medication"; // This will link to a Thymeleaf template named "medication.html"
    }
    @GetMapping("/children/child_info/{childId}/diaper")
    public String showDiaperChangePage(@PathVariable Long childId, Model model) {
        Child child = childService.getChild(childId);  // Fetch child details
        if (child == null) {
            model.addAttribute("error", "Child not found.");
            return "error"; // Redirect to error page if child not found
        }

        List<DiaperChange> diaperChanges = diaperChangeService.getAllDiaperChangesByChildId(childId);
        List<Child> children = childService.getAllChildren();  // Fetch all children
        model.addAttribute("children", children);
        model.addAttribute("child", child);
        model.addAttribute("diaperChanges", diaperChanges);
        return "diaperchange";  // This should be your Thymeleaf HTML file (diaperchange.html)
    }


}
