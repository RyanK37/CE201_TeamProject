package com.childcare.springbootapp.service;

import com.childcare.springbootapp.model.Temperature;
import com.childcare.springbootapp.repository.TemperatureRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TemperatureService {

    @Autowired
    private TemperatureRepository temperatureRepository;

    // Save temperature record
    public void saveTemperature(Temperature temperature) {
        temperatureRepository.save(temperature);
    }

    // Get all temperature records for a child
    public List<Temperature> getTemperaturesByChildId(Long childId) {
        return temperatureRepository.findByChildId(childId);
    }
}
