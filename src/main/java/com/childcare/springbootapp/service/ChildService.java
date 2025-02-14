package com.childcare.springbootapp.service;

import com.childcare.springbootapp.model.Child;
import com.childcare.springbootapp.model.User;
import com.childcare.springbootapp.repository.ChildRepository;
import com.childcare.springbootapp.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class ChildService {
    @Autowired
    private ChildRepository childRepository;
    @Autowired
    private UserRepository userRepository;

    public ChildService(ChildRepository childRepository) {
        this.childRepository = childRepository;
    }

    public void saveChild(Child child, Long userId) {
        User user = userRepository.findById(userId).orElseThrow(() -> new RuntimeException("User not found"));
        child.setUser(user);
        childRepository.save(child);
    }

    public Child getChild(Long id) {
        return childRepository.findById(id).orElseThrow(() -> new RuntimeException("Child not found"));
    }

    public List<Child> findChildrenByUserId(Long userId) {
        return childRepository.findAllByUserId(userId);
    }

    public void deleteChild(Long id) {
        childRepository.deleteById(id);
    }

}
