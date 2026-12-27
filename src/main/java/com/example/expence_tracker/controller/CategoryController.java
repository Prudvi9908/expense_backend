package com.example.expence_tracker.controller;

import com.example.expence_tracker.entity.Category;
import com.example.expence_tracker.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/category")
@CrossOrigin(origins = "http://localhost:5173")
public class CategoryController {
    @Autowired
    private CategoryService categoryService;

    @PostMapping("/insert")
    public Category saveCategory(@RequestBody Category category) {
        return categoryService.saveCategory(category);
    }

    @PostMapping("/insertall")
    public List<Category> saveAll(@RequestBody List<Category> categories) {
        return categoryService.saveAll(categories);
    }

    @GetMapping("/fetch")
    public List<Category> fetch() {
        return categoryService.fetch();
    }

    @GetMapping("/fetchbyid/{id}")
    public Category fetchById(@PathVariable Integer id) {
        return categoryService.fetchById(id);
    }

    @PutMapping("/update/{id}")
    public Category update(@PathVariable Integer id, @RequestBody Category category) {
        return categoryService.update(id, category);
    }

    @DeleteMapping("/delete/{id}")
    public void delete(@PathVariable Integer id) {
        categoryService.delete(id);
    }
}
