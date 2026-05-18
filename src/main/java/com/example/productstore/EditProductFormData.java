package com.example.productstore;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
public class EditProductFormData {
    private Long id;
    private String name;
    private double weight;
    private double price;
    private Long categoryId;

    public static EditProductFormData fromProduct(Product product) {
        EditProductFormData result = new EditProductFormData();
        result.id = product.getId();
        result.name = product.getName();
        result.weight = product.getWeight();
        result.price = product.getPrice();

        if (product.getCategory() == null) {
            result.categoryId = 0L;
        } else {
            result.categoryId = product.getCategory().getId();
        }

        return result;
    }
}

