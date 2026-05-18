package com.example.productstore;

import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CategoryService {
    private final CategoryRepository categoryRepository;

    public CategoryService(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    public List<Category> getAllCategories() { return categoryRepository.findAll(); }

    public Category getCategoryById(long id) {
        var opt = categoryRepository.findById(id);
        return opt.isEmpty() ? null : opt.get();
    }

    public Category addCategory(Category c) {
        if (categoryRepository.existsByName(c.getName())) {
            throw new IllegalArgumentException("Category name must be unique.");
        }
        return categoryRepository.save(c);
    }
    public Category updateCategory(Category c) {
        if (categoryRepository.existsByNameAndIdNot(c.getName(), c.getId())) {
            throw new IllegalArgumentException("Category name must be unique.");
        }
        return categoryRepository.save(c);
    }
    public void deleteCategoryById(long id) { categoryRepository.deleteById(id); }
}
