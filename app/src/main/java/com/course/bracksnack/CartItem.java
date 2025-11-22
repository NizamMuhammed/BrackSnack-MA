package com.course.bracksnack;

public class CartItem {
    private Product product;
    // Add other fields if needed, e.g., quantity

    public CartItem(Product product) {
        this.product = product;
    }

    public Product getProduct() {
        return product;
    }

    // Add other getter/setter methods if needed
}

