package com.example.productstore.api;

import com.example.productstore.Category;
import com.example.productstore.CategoryService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/category")
public class CategoryApiController {

    private final CategoryService categoryService;

    public CategoryApiController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    @GetMapping
    public List<Category> getAll() {
        return categoryService.getAllCategories();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Category> getById(@PathVariable long id) {
        Category c = categoryService.getCategoryById(id);
        if (c == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(c);
    }

    @PostMapping
    public ResponseEntity<Category> create(@RequestBody Category category) {
        category.setId(null);
        Category saved = categoryService.addCategory(category);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Category> update(@PathVariable long id, @RequestBody Category category) {
        Category existing = categoryService.getCategoryById(id);
        if (existing == null) return ResponseEntity.notFound().build();

        category.setId(id);
        Category saved = categoryService.updateCategory(category);
        return ResponseEntity.ok(saved);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable long id) {
        Category existing = categoryService.getCategoryById(id);
        if (existing == null) return ResponseEntity.notFound().build();

        categoryService.deleteCategoryById(id);
        return ResponseEntity.noContent().build();
    }
}
