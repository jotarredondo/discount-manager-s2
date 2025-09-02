package com.duoc.controller;

import com.duoc.service.DiscountManager;

public class DiscountController {
    private final DiscountManager discountManager = DiscountManager.getInstance();

    public void resetDiscounts() {
        discountManager.reset();
    }

    public void applyPercentage(int percent) {
        discountManager.addPercentageDiscount(percent);
    }

    public void applyCategory(String category, int percent) {
        discountManager.addCategoryDiscount(category, percent);
    }

    public int getDiscountedPrice(String name, ProductController productController) {
        var product = productController.getByName(name);
        if (product == null) return -1;
        return discountManager.getPrice(product);
    }
}
