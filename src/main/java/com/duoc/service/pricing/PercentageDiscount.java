package com.duoc.service.pricing;

import com.duoc.model.Product;

public class PercentageDiscount extends DiscountDecorator {
    private final int percent; // 10 = 10%

    public PercentageDiscount(Component component, int percent) {
        super(component);
        this.percent = percent;
    }

    @Override
    public int priceOf(Product product) {
        int base = super.priceOf(product);
        return Math.round(base * (100 - percent) / 100f);
    }
}
