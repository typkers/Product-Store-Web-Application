package com.example.productstore;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/admin/product")
public class ProductController {

    private final ProductService productService;
    private final CategoryService categoryService;
    private final SeedService seedService;

    public ProductController(ProductService productService,
                             CategoryService categoryService,
                             SeedService seedService) {
        this.productService = productService;
        this.categoryService = categoryService;
        this.seedService = seedService;
    }

    @GetMapping("")
    public String list(Model model) {
        List<Product> products = productService.getAllProducts();
        List<ProductRowModel> productRows = new ArrayList<>();

        for (Product p : products) {
            productRows.add(ProductRowModel.fromProduct(p));
        }

        model.addAttribute("productRows", productRows);
        model.addAttribute("categoryList", categoryService.getAllCategories());
        return "product/index";
    }

    @GetMapping("/seed")
    public String seed() {
        seedService.seed();
        return "redirect:/admin/product";
    }

    @GetMapping("/details")
    public String details(@RequestParam("id") long id, Model model) {
        Product product = productService.getProductById(id);
        if (product == null) {
            return "redirect:/admin/product";
        }

        model.addAttribute("product", product);
        return "product/details";
    }

    @GetMapping("/add")
    public String addForm(Model model) {
        model.addAttribute("productForm", new EditProductFormData());
        model.addAttribute("categories", categoryService.getAllCategories());
        return "product/add";
    }

    @PostMapping("/add")
    public String add(@ModelAttribute("productForm") EditProductFormData form,
                      Model model) {

        if (form.getPrice() <= 0) {
            model.addAttribute("error", "Price must be greater than 0");
            model.addAttribute("categories", categoryService.getAllCategories());
            return "product/add";
        }

        if (form.getWeight() <= 0) {
            model.addAttribute("error", "Weight must be greater than 0");
            model.addAttribute("categories", categoryService.getAllCategories());
            return "product/add";
        }

        Category category = categoryService.getCategoryById(form.getCategoryId());
        if (category == null) {
            return "redirect:/admin/product";
        }

        Product product = new Product();
        product.setName(form.getName());
        product.setWeight(form.getWeight());
        product.setPrice(form.getPrice());
        product.setCategory(category);

        productService.addProduct(product);
        return "redirect:/admin/product";
    }

    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable long id, Model model) {
        Product product = productService.getProductById(id);
        if (product == null) {
            return "redirect:/admin/product";
        }

        model.addAttribute("productForm", EditProductFormData.fromProduct(product));
        model.addAttribute("categories", categoryService.getAllCategories());
        return "product/edit";
    }

    @PostMapping("/edit")
    public String edit(@ModelAttribute("productForm") EditProductFormData form,
                       Model model) {

        if (form.getPrice() <= 0) {
            model.addAttribute("error", "Price must be greater than 0");
            model.addAttribute("categories", categoryService.getAllCategories());
            return "product/edit";
        }

        if (form.getWeight() <= 0) {
            model.addAttribute("error", "Weight must be greater than 0");
            model.addAttribute("categories", categoryService.getAllCategories());
            return "product/edit";
        }

        Product product = productService.getProductById(form.getId());
        if (product == null) {
            return "redirect:/admin/product";
        }

        Category category = categoryService.getCategoryById(form.getCategoryId());
        if (category == null) {
            return "redirect:/admin/product";
        }

        product.setName(form.getName());
        product.setWeight(form.getWeight());
        product.setPrice(form.getPrice());
        product.setCategory(category);

        productService.updateProduct(product);
        return "redirect:/admin/product";
    }


    @PostMapping("/delete")
    public String delete(@RequestParam("id") long id) {
        productService.deleteProductById(id);
        return "redirect:/admin/product";
    }
}
