package com.childcare.springbootapp.controller;

import com.childcare.springbootapp.model.*;
import com.childcare.springbootapp.service.*;
import com.itextpdf.text.*;
import com.itextpdf.text.pdf.PdfWriter;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import com.itextpdf.text.pdf.PdfWriter;

import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Controller
public class PDfGenerator {
    @Autowired
    private ChildService childService;

    @Autowired
    private FoodService foodService;

    @Autowired
    private DiaperChangeService diaperChangeService;

    @Autowired
    private SleepService sleepService;

    @Autowired
    private MedicationService medicationService;

    @Autowired
    private TemperatureService temperatureService;

    @Autowired
    private GrowthService growthService;



    @PostMapping("/children/child_info/child/PDF")
    public void generate_pdf(HttpServletResponse response, @RequestParam Long child_id, @RequestParam LocalDate date) throws IOException, DocumentException {
        response.setContentType("application/pdf");
        response.setHeader("Content-Disposition", "attachment; filename=iTextHelloWorld.pdf");

        Document document = new Document();
        PdfWriter.getInstance(document, response.getOutputStream());

        document.open();
        Font titleFont = FontFactory.getFont(FontFactory.HELVETICA, 14, BaseColor.BLACK);

        Font sectionFont = FontFactory.getFont(FontFactory.HELVETICA, 14, BaseColor.BLACK);
        sectionFont.setStyle(Font.UNDERLINE);
        Font contentFont = FontFactory.getFont(FontFactory.HELVETICA, 12, BaseColor.BLACK);

        String childName = childService.getChild(child_id).getName();
        String reportDate = date.toString();
        DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("hh:mm a");

        //  ===================================================================================================================================///
        Paragraph title =new Paragraph("Daily Report", titleFont);
        title.setAlignment(Element.ALIGN_CENTER);
        document.add(title);
        document.add(new Paragraph("Name: " + childName, contentFont));
        document.add(new Paragraph("Date: " + reportDate, contentFont));
        document.add(new Paragraph("\n"));

        //  ===================================================================================================================================///

        document.add(new Paragraph("Meals:", sectionFont));
        List<Food> meals = foodService.findAllByChildIdAndDate(child_id, date);
        if (meals.isEmpty()) {
            document.add(new Paragraph("No food data for this day!", contentFont));
        }
        for (Food meal : meals) {
            // Assuming meal.getTime() returns time in LocalTime format, e.g., 08:00
            // Format the meal time to 12-hour format with AM/PM
            String formattedTime = meal.getTime().format(timeFormatter);
            LocalTime mealTime = meal.getTime();
            String mealCategory;

            // Define meal time ranges
            LocalTime breakfastStart = LocalTime.of(6, 0);
            LocalTime breakfastEnd = LocalTime.of(9, 0);

            LocalTime lunchStart = LocalTime.of(11, 0);
            LocalTime lunchEnd = LocalTime.of(13, 0);

            LocalTime dinnerStart = LocalTime.of(18, 0);
            LocalTime dinnerEnd = LocalTime.of(22, 0);

            // Categorize meal based on time
            if (!mealTime.isBefore(breakfastStart) && !mealTime.isAfter(breakfastEnd)) {
                mealCategory = "Breakfast";
            } else if (!mealTime.isBefore(lunchStart) && !mealTime.isAfter(lunchEnd)) {
                mealCategory = "Lunch";
            } else if (!mealTime.isBefore(dinnerStart) && !mealTime.isAfter(dinnerEnd)) {
                mealCategory = "Dinner";
            } else {
                mealCategory = "Snack/Other";
            }

            String quantityDescription = "";
            float amount = meal.getAmount();

            if (amount == 0.0) {
                quantityDescription = "None of it.";
            } else if (amount == 0.25) {
                quantityDescription = "Some of it.";
            } else if (amount == 0.5) {
                quantityDescription = "Half of it.";
            } else if (amount == 0.75) {
                quantityDescription = "Most of it.";
            } else if (amount == 1.0) {
                quantityDescription = "All of it.";
            } else {
                quantityDescription = "Unknown Amount.";
            }


            document.add(new Paragraph( mealCategory + " at"+ formattedTime + ": "  + meal.getName() + " : " + quantityDescription + "\n", contentFont));
        }
        document.add(new Paragraph("\n"));

        //  ===================================================================================================================================///

        document.add(new Paragraph("Sleep Time:", sectionFont));
        List<Sleep> sleeps = sleepService.getSleepByDate(child_id, date.atStartOfDay(),date.atTime(LocalTime.MAX));

        if (sleeps.isEmpty()) {
            document.add(new Paragraph("No sleep data for this day!", contentFont));
        }

        LocalTime dayStart = LocalTime.of(12, 0); // 12:00 PM
        LocalTime dayEnd = LocalTime.of(14, 0);   // 2:00 PM
        LocalTime nightStart = LocalTime.of(20, 0); // 8:00 PM
        LocalTime nightEnd = LocalTime.of(6, 0);   // 6:00 AM



        for (Sleep sleep : sleeps) {
            LocalTime startTime = sleep.getStartTime().toLocalTime();
            if (!startTime.isBefore(dayStart) && !startTime.isAfter(dayEnd)) {
                String formattedTime = sleep.getStartTime().format(timeFormatter);
                String formattedEndTime = sleep.getEndTime().format(timeFormatter);
                document.add(new Paragraph("Day Time Nap: " + formattedTime + " to " + formattedEndTime + "\n", contentFont ));
            }

            else if (!startTime.isBefore(nightStart) || !startTime.isAfter(nightEnd)) {
                String formattedTime = sleep.getStartTime().format(timeFormatter);
                String formattedEndTime = sleep.getEndTime().format(timeFormatter);
                document.add(new Paragraph("Night Time Sleep Start: " + formattedTime + " to " + formattedEndTime + "\n", contentFont ));
            }
        }
        document.add(new Paragraph("\n"));

        //  ===================================================================================================================================///

        document.add(new Paragraph("Nappy changes/Toilet:", sectionFont));
        List<DiaperChange> diaperChanges = diaperChangeService.getAllDiaperChangeByChildIdAndDate(child_id, date);

        if (diaperChanges.isEmpty()) {
            document.add(new Paragraph("No diaper change data for this day!", contentFont));
        }

        for (DiaperChange diaperChange : diaperChanges) {
            document.add(new Paragraph(diaperChange.getType() + " nappy at " + diaperChange.getTime().format(timeFormatter) + "\n", contentFont));
        }
        document.add(new Paragraph("\n"));

        //  ===================================================================================================================================///

        document.add(new Paragraph("Temperature:", sectionFont));
        List<Temperature> temperatures = temperatureService.getTemperaturesByChildIdAndDate(child_id, date);

        if (temperatures.isEmpty()) {
            document.add(new Paragraph("No temperature data for this day!", contentFont));
        }

        for (Temperature temperature : temperatures) {
            document.add(new Paragraph(temperature.getTemperature() + " °C at " + temperature.getTime().format(timeFormatter) + "\n", contentFont));
        }
        document.add(new Paragraph("\n"));

        //  ===================================================================================================================================///

        document.add(new Paragraph("Medication:", sectionFont));
        List<Medication> medications = medicationService.findAllByChildIdAndDate(child_id, date);

        if (medications.isEmpty()) {
            document.add(new Paragraph("No medication data for this day!", contentFont));
        }
        for (Medication medication : medications) {
            document.add(new Paragraph(medication.getMedicationType() + " at " + medication.getTime().format(timeFormatter) + "\n", contentFont));
        }
        document.add(new Paragraph("\n"));

        //  ===================================================================================================================================///

        document.add(new Paragraph("Any comments:", sectionFont));
        List<Growth> growths = growthService.findByChildIdOrderByDateAsc(child_id);
        boolean isWeightIncreasing = true;
        boolean isHeightIncreasing = true;

        for (int i = 1; i < growths.size(); i++) {
            Growth previousGrowth = growths.get(i - 1);
            Growth currentGrowth = growths.get(i);

            if (currentGrowth.getWeight() <= previousGrowth.getWeight()) {
                isWeightIncreasing = false;
            }
            if (currentGrowth.getHeight() <= previousGrowth.getHeight()) {
                isHeightIncreasing = false;
            }
        }
        if (isWeightIncreasing && isHeightIncreasing) {
            document.add(new Paragraph("According to growth data over time, the child is growing healthily.", contentFont));
        } else {
            document.add(new Paragraph("According to growth data over time, the child's growth shows signs of concern (either weight or height is not increasing)", contentFont));
        }

        document.close();
    }
}
