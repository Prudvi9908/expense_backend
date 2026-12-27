package com.example.expence_tracker.service;

import com.example.expence_tracker.entity.Category;
import com.example.expence_tracker.repository.CategoryRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryService {
    private final CategoryRepo categoryRepo;

    public Category saveCategory(Category category) {
        return categoryRepo.save(category);
    }

    public List<Category> saveAll(List<Category> categories) {
        return categoryRepo.saveAll(categories);
    }

    public List<Category> fetch() {
        return categoryRepo.findAll();
    }

    public Category fetchById(Integer id) {
        return categoryRepo.findById(id).orElse(null);
    }

    public Category update(Integer id, Category category) {
        Category existingCategory = categoryRepo.findById(id).orElse(null);

        if (existingCategory != null) {
            existingCategory.setName(category.getName());
            existingCategory.setType(category.getType());
            return categoryRepo.save(existingCategory);
        }

        return null;
    }

    public void delete(Integer id) {
        categoryRepo.deleteById(id);
    }
}
