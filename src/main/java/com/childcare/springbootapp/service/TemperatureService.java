package com.childcare.springbootapp.service;

import com.childcare.springbootapp.model.Child;
import com.childcare.springbootapp.model.Temperature;
import com.childcare.springbootapp.repository.ChildRepository;
import com.childcare.springbootapp.repository.TemperatureRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.swing.*;
import java.time.LocalDate;
import java.util.List;

@Service
public class TemperatureService {

    @Autowired
    private TemperatureRepository temperatureRepository;

    @Autowired
    private ChildRepository childRepository;

    public void saveTemperature(Temperature temperature, Long childId) {
        Child child = childRepository.findById(childId).orElseThrow(() -> new RuntimeException("Child not found"));
        temperature.setChild(child);
        temperatureRepository.save(temperature);
    }

    public List<Temperature> getTemperaturesByChildId(Long childId) {
        return temperatureRepository.findAllByChildId(childId);
    }

    public List<Temperature> getTemperaturesByChildId_Date(Long childId, LocalDate start, LocalDate end) {
        return temperatureRepository.findAllByChildIdAndDateBetween(childId, start, end);
    }

    public void deleteTemperature(Long tempId) {
        temperatureRepository.deleteById(tempId);
    }

    public List<Temperature> getTemperaturesByChildIdAndDate(Long childId, LocalDate date) {
        return temperatureRepository.findAllByChildIdAndDate(childId, date);
    }
}
