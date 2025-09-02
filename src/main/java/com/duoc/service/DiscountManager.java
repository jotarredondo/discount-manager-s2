package com.duoc.service;

import com.duoc.model.Product;
import com.duoc.service.pricing.BasePrice;
import com.duoc.service.pricing.CategoryDiscount;
import com.duoc.service.pricing.Component;
import com.duoc.service.pricing.PercentageDiscount;

public class DiscountManager {
    private static DiscountManager instance;
    private Component discountChain;

    private DiscountManager() {
        discountChain = new BasePrice(); // precio base sin descuento
    }

    public static DiscountManager getInstance() {
        if (instance == null) {
            instance = new DiscountManager();
        }
        return instance;
    }

    public void reset() {
        discountChain = new BasePrice();
    }

    public void addPercentageDiscount(int percent) {
        discountChain = new PercentageDiscount(discountChain, percent);
    }

    public void addCategoryDiscount(String category, int percent) {
        discountChain = new CategoryDiscount(discountChain, category, percent);
    }

    public int getPrice(Product product) {
        return discountChain.priceOf(product);
    }
}