package com.childcare.springbootapp.service;


import com.childcare.springbootapp.model.Sleep;
import com.childcare.springbootapp.model.Child;
import com.childcare.springbootapp.repository.ChildRepository;
import com.childcare.springbootapp.repository.SleepRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class SleepService {
    @Autowired
    private SleepRepository sleepRepository;

    @Autowired
    private ChildRepository childRepository;

    public void saveSleep(Sleep sleep, Long childId) {
        Child child = childRepository.findById(childId).orElseThrow(() -> new RuntimeException("Child not found"));
        sleep.setChild(child);
        sleepRepository.save(sleep);
    }

    public List<Sleep> getAllSleeps(Long childId) {
        return sleepRepository.findAllByChildId(childId);
    }

    public List<Sleep> getSleepByDate(Long childId, LocalDateTime startOfDay, LocalDateTime endOfDay) {
        return sleepRepository.findByChildIdAndStartTimeBetween(childId, startOfDay, endOfDay);
    }

    public void deleteSleep(Long sleep_id) {
        sleepRepository.deleteById(sleep_id);
    }


}
