package com.example.productstore;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin/category")
public class CategoryController {

    private final CategoryService categoryService;

    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }


    @GetMapping("/add")
    public String addForm(Model model) {
        model.addAttribute("category", new Category());
        return "category/add";
    }

    @PostMapping("/add")
    public String add(@ModelAttribute Category category, Model model) {
        try {
            categoryService.addCategory(category);
            return "redirect:/product/";
        } catch (IllegalArgumentException ex) {
            model.addAttribute("category", category);
            model.addAttribute("error", ex.getMessage());
            return "category/add";
        }
    }

    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable long id, Model model) {
        Category category = categoryService.getCategoryById(id);
        if (category == null) {
            return "redirect:/category/";
        }
        model.addAttribute("category", category);
        return "category/edit";
    }

    @PostMapping("/edit")
    public String edit(@ModelAttribute Category category, Model model) {
        try {
            categoryService.updateCategory(category);
            return "redirect:/product/";
        } catch (IllegalArgumentException ex) {
            model.addAttribute("category", category);
            model.addAttribute("error", ex.getMessage());
            return "category/edit";
        }
    }

    @PostMapping("/delete")
    public String delete(@RequestParam("id") long id) {
        categoryService.deleteCategoryById(id);
        return "redirect:/product/";
    }
}