package com.example.productstore;

import lombok.*;

@Getter
public class ProductRowModel {
    private Long id;
    private String name;
    private double weight;
    private double price;
    private String categoryName;

    public static ProductRowModel fromProduct(Product p) {
        ProductRowModel r = new ProductRowModel();
        r.id = p.getId();
        r.name = p.getName();
        r.weight = p.getWeight();
        r.price = p.getPrice();
        r.categoryName = (p.getCategory() == null) ? "---" : p.getCategory().getName();
        return r;
    }
}
