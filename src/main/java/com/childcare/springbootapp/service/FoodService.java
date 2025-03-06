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

    public void saveFood(Food food, Long childId) {
        Child child = childRepository.findById(childId).orElseThrow(() -> new RuntimeException("Child not found"));
        food.setChild(child);
        foodRepository.save(food);
    }

    public List<Food> findAllByChildIdAndDate(Long childId, LocalDate date) {
        return foodRepository.findAllByChildIdAndDate(childId, date);
    }

    public List<Food> getAllFoodsByChildId(Long childId) {
        return foodRepository.findAllByChildId(childId);
    }

    public List<Food> getAllFoodsByDate(Long childId, LocalDate startDate, LocalDate endDate) {
        return foodRepository.findByChildIdAndDateBetween(childId, startDate, endDate);
    }

    public List<Food> getAllFoodsByType(Long childId, String type ) {
        return foodRepository.findByChildIdAndType(childId, type);
    }

    public void deleteFood(Long id) {
        foodRepository.deleteById(id);
    }

    public List<Food> getAllFoodByTypeAndDate(Long childId, String type, LocalDate startDate, LocalDate endDate) {
        if (!type.equals("All")) {
            return foodRepository.findByChildIdAndDateBetweenAndType(childId, startDate, endDate, type);
        }
        return foodRepository.findByChildIdAndDateBetween(childId, startDate, endDate);
    }

    public int totalAmount(List<Food> foods) {
        int total_amount = 0;
        for (Food food : foods) {
            total_amount += food.getQuantity();
        }
        return total_amount;
    }
}
