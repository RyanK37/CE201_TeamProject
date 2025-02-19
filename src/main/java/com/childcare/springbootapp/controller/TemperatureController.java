package com.childcare.springbootapp.controller;

import com.childcare.springbootapp.model.Temperature;
import com.childcare.springbootapp.service.TemperatureService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/temperature")
public class TemperatureController {

    @Autowired
    private TemperatureService temperatureService;

    @PostMapping("/add")
    public String addTemperature(@RequestBody Temperature temperature) {
        temperatureService.saveTemperature(temperature);
        return "Temperature record added successfully!";
    }

    @GetMapping("/child/{childId}")
    public List<Temperature> getTemperaturesByChild(@PathVariable Long childId) {
        return temperatureService.getTemperaturesByChildId(childId);
    }
}
