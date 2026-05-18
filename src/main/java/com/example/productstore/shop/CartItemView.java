package com.example.productstore.shop;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor

public class CartItemView {
    public Integer productId;
    public String productName;
    public double price;
    public int quantity;
    public double lineTotal;
}
