package com.childcare.springbootapp.repository;

import com.childcare.springbootapp.model.Child;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface  ChildRepository extends JpaRepository<Child, Long> {
    List<Child> findAllByUserId(Long user_id);
}