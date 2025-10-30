package com.example.assignment.service;
import com.example.assignment.entity.Category;
import com.example.assignment.repository.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryService {

    @Autowired
    private CategoryRepository categoryRepository;

    public List<Category> findAll() {
        // bổ sung logic sau vào đây.
        return categoryRepository.findAll();
    }
}