package com.examly.springapp.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.examly.springapp.model.Category;

@Service
public class CategoryService {

    private final List<Category> categories = new ArrayList<>();

    public Category addCategory(Category category) {
        if (categories.isEmpty()) {
            category.setCategoryId(1L);
        } else {
            long nextId = categories.get(categories.size() - 1).getCategoryId() + 1;
            category.setCategoryId(nextId);
        }
        categories.add(category);
        return category;
    }

    public List<Category> getAllCategories() {
        return categories;
    }

    public Category getCategoryById(Long id) {
        return categories.stream()
                .filter(c -> c.getCategoryId().equals(id))
                .findFirst()
                .orElse(null);
    }
}
