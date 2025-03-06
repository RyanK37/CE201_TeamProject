package com.childcare.springbootapp.service;


import com.childcare.springbootapp.model.Growth;
import com.childcare.springbootapp.model.Child;
import com.childcare.springbootapp.repository.ChildRepository;
import com.childcare.springbootapp.repository.GrowthRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;


@Service
public class GrowthService {

    @Autowired
    private GrowthRepository growthRepository;

    @Autowired
    private ChildRepository childRepository;

    public void saveGrowth(Growth growth, Long childId) {
        Child child = childRepository.findById(childId).orElseThrow(() -> new RuntimeException("Child not found"));
        growth.setChild(child);
        growthRepository.save(growth);
    }

    public List<Growth> getAllGrowthDataByChildId(Long childId) {
        return growthRepository.findAllByChildId(childId);
    }

    public List<Growth> filterByDate(Long childId,LocalDate start, LocalDate end) {
        return growthRepository.findByChildIdAndDateBetween(childId, start, end);
    }

    public void deleteGrowth(Long food_id) {
        growthRepository.deleteById(food_id);
    }

    public List<Growth> findByChildIdOrderByDateAsc(Long childId) {
        return growthRepository.findByChildIdOrderByDateAsc(childId);
    }

}
