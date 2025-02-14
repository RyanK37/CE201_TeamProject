package com.childcare.springbootapp.service;


import com.childcare.springbootapp.model.Food;
import com.childcare.springbootapp.model.Child;
import com.childcare.springbootapp.repository.ChildRepository;
import com.childcare.springbootapp.repository.FoodRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class FoodService {
    @Autowired
    private FoodRepository foodRepository;

    @Autowired
    private ChildRepository childRepository;


    public FoodService(FoodRepository foodRepository) {
        this.foodRepository = foodRepository;
    }

    public void saveFood(Food food, Long childId) {
        Child child = childRepository.findById(childId).orElseThrow(() -> new RuntimeException("Child not found"));
        food.setChild(child);
        foodRepository.save(food);
    }

    public List<Food> getAllFoodsByChildId(Long childId) {
        return foodRepository.findAllByChildId(childId);
    }

    public List<Food> getAllFoodsByDate(Long childId, LocalDate startdate, LocalDate enddate) {
        return foodRepository.findByChildIdAndDateBetween(childId, startdate, enddate);
    }

    public List<Food> getAllFoodsByType(Long childId, String type ) {
        return foodRepository.findByChildIdAndType(childId, type);
    }


    public int totalAmount(List<Food> foods) {
        int total_amount = 0;
        for (Food food : foods) {
            total_amount += food.getQuantity();
        }
        return total_amount;
    }
}
