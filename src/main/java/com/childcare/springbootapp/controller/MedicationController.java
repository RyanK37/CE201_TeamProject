package com.childcare.springbootapp.controller;

import com.childcare.springbootapp.model.Medication;
import com.childcare.springbootapp.model.MedicationPlan;
import com.childcare.springbootapp.model.Temperature;
import com.childcare.springbootapp.repository.ChildRepository;
import com.childcare.springbootapp.service.MedicationPlanService;
import com.childcare.springbootapp.service.MedicationService;
import com.childcare.springbootapp.service.TemperatureService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Controller
public class MedicationController {

    @Autowired
    private MedicationService medicationService;

    @Autowired
    private MedicationPlanService medicationPlanService;

    @Autowired
    private TemperatureService temperatureService;

    // Add a medication record
    @GetMapping("/children/child_info/{childId}/medication")
    public String medication(@PathVariable Long childId, Model model) {
        List<Medication> medications = medicationService.getMedicationsByChildId(childId);
        List<MedicationPlan> medicationPlans = medicationPlanService.getMedicationPlansByChildId(childId);
        List<Temperature> temperatures = temperatureService.getTemperaturesByChildId(childId);
        model.addAttribute("child_id", childId);
        model.addAttribute("medications", medications);
        model.addAttribute("medicationPlans", medicationPlans);
        model.addAttribute("temperatures", temperatures);
        return "medication";
    }

    //    =============================================================================================================     //

    @PostMapping("/children/child_info/child/medication/add")
    public String addMedication(
            @RequestParam String medication_type_first,
            @RequestParam String infection_type_first,
            @RequestParam LocalDate date,
            @RequestParam LocalTime time,
            @RequestParam String amount,
            @RequestParam Long child_id) {

        Medication medication = new Medication();
        medication.setMedicationType(medication_type_first);  // Assuming your Medication class has a setter for this
        medication.setInfectionType(infection_type_first);    // Assuming your Medication class has a setter for this
        medication.setAmount(Double.parseDouble(amount));
        medication.setTime(time);
        medication.setDate(date);
        medicationService.saveMedication(medication, child_id);
        return "redirect:/children/child_info/" + child_id + "/medication";
    }

    @PostMapping("/children/child_info/child/medicationplan/add")
    public String addMedicationPlan(
            @RequestParam String medication_type_second,
            @RequestParam String infection_type_second,
            @RequestParam LocalDate start_date,
            @RequestParam LocalDate end_date,
            @RequestParam Double amount,  // Manually set the amount
            @RequestParam int frequency,  // Manually set the frequency
            @RequestParam int intervalHours,  // Manually set the interval in hours
            @RequestParam LocalDate nextDosageDate,  // Manually set the next dosage date
            @RequestParam LocalTime nextDosageTime,  // Manually set the next dosage time
            @RequestParam Long child_id) {

        // Create a new MedicationPlan object
        MedicationPlan medicationPlan = new MedicationPlan();

        // Set the values for the medication plan
        medicationPlan.setMedicationType(medication_type_second);
        medicationPlan.setInfectionType(infection_type_second);
        medicationPlan.setStartDate(start_date);
        medicationPlan.setEndDate(end_date);
        medicationPlan.setAmount(amount);  // Set amount
        medicationPlan.setFrequency(frequency);  // Set frequency
        medicationPlan.setIntervalHours(intervalHours);  // Set interval in hours
        medicationPlan.setNextDosageDate(nextDosageDate);  // Set next dosage date
        medicationPlan.setNextDosageTime(nextDosageTime);  // Set next dosage time

        // Save the medication plan with the associated child
        medicationPlanService.saveMedicationPlan(medicationPlan, child_id);

        return "redirect:/children/child_info/" + child_id + "/medication";
    }



    @PostMapping("/children/child_info/child/temperature/add")
    public String addTemperature(
            @RequestParam double temperature,
            @RequestParam String unit,
            @RequestParam LocalDate date,
            @RequestParam Long child_id,
            @RequestParam LocalTime time) {
        System.out.println(temperature);
        Temperature new_temperature = new Temperature();
        if (unit.equals("Fahrenheit")) {
            double celsius = (temperature - 32) * 5.0 / 9.0;
            celsius = Math.round(celsius * 100.0) / 100.0;
            new_temperature.setTemperature(celsius);
        } else {
            new_temperature.setTemperature(temperature);
        }

        new_temperature.setDate(date);
        new_temperature.setTime(time);
        temperatureService.saveTemperature(new_temperature, child_id);
        return "redirect:/children/child_info/" + child_id + "/medication";
    }

    //    =============================================================================================================     //

    @PostMapping("/children/child_info/child/medication/delete")
    public String deleteMedication(Long medication_id, Long child_id) {
        medicationService.deleteMedication(medication_id);
        return "redirect:/children/child_info/" + child_id + "/medication";
    }

    @PostMapping("/children/child_info/child/medicationplan/delete")
    public String deleteMedicationPlan(Long medicationPlan_id, Long child_id) {
        medicationPlanService.deleteMedicationPlan(medicationPlan_id);
        return "redirect:/children/child_info/" + child_id + "/medication";
    }

    @PostMapping("/children/child_info/child/temperature/delete")
    public String deleteTemperature(Long temperature_id, Long child_id) {
        temperatureService.deleteTemperature(temperature_id);
        return "redirect:/children/child_info/" + child_id + "/medication";
    }

    //    =============================================================================================================     //

    @GetMapping("/children/child_info/child/medication/filter")
    @ResponseBody
    public List<Medication> medicationFilter(
            @RequestParam Long child_id,
            @RequestParam String medicationType,
            @RequestParam String infectionType,
            @RequestParam LocalDate startDate,
            @RequestParam LocalDate endDate) {

        List<Medication> temp;
        System.out.println(child_id);
        System.out.println(medicationType);
        System.out.println(infectionType);
        System.out.println(startDate);
        System.out.println(endDate);
        // If medicationType and infectionType are provided, filter by them
        if (medicationType.equals("All") && (infectionType.equals("All"))) {
            temp = medicationService.findAllByChildIdAndDateBetween(child_id, startDate, endDate);
        }
        else if (!medicationType.equals("All") && (infectionType.equals("All"))) {
            temp = medicationService.findAllByChildIdAndMedicationTypeAndDateBetween(child_id, medicationType, startDate, endDate);
        }
        else if (medicationType.equals("All") && !infectionType.equals("All")) {
            temp = medicationService.findAllByChildIdAndInfectionTypeAndDateBetween(child_id, infectionType, startDate, endDate);
        }
        else {
            temp = medicationService.getMedicationsByChildId(child_id);
        }
        return  temp;
    }

    //    =============================================================================================================     //

    @GetMapping("/children/child_info/child/medicationplan/filter")
    @ResponseBody
    public List<MedicationPlan> medicationPlanFilter(
            @RequestParam Long child_id,
            @RequestParam String medicationType,
            @RequestParam String infectionType,
            @RequestParam LocalDate startDate,
            @RequestParam LocalDate endDate) {
        List<MedicationPlan> temp;

        System.out.println(child_id);
        System.out.println(medicationType);
        System.out.println(infectionType);
        System.out.println(startDate);
        System.out.println(endDate);
        if (medicationType.equals("All")) {
            temp = medicationPlanService.findAllByChildIdAndInfectionTypeAndStartDateBetween(child_id, infectionType, startDate, endDate);
        }
        else if (infectionType.equals("All")) {
            temp = medicationPlanService.findAllByChildIdAndMedicationTypeAndStartDateBetween(child_id, medicationType, startDate, endDate);
        }
        else  {
            temp = medicationPlanService.findAllByChildIdAndStartDateBetween(child_id, startDate, endDate);
        }
        System.out.println(temp.size());
        return temp;
    }

    //    =============================================================================================================     //

    @GetMapping("/children/child_info/child/temperature/filter")
    @ResponseBody
    public List<Temperature> temperatureFilter(Long child_id, LocalDate startDate, LocalDate endDate) {
        List<Temperature> temp = temperatureService.getTemperaturesByChildId_Date(child_id, startDate, endDate);
        System.out.println(child_id);
        System.out.println(startDate);
        System.out.println(endDate);
        System.out.println(temperatureService.getTemperaturesByChildId(child_id));
        System.out.println(temp);
        return temp;
    }

    //    =============================================================================================================     //

}
