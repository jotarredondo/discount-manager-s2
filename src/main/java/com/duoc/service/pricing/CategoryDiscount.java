package com.duoc.service.pricing;

import com.duoc.model.Product;

public class CategoryDiscount extends DiscountDecorator {
    private final String targetCategory;
    private final int percent;

    public CategoryDiscount(Component component, String targetCategory, int percent) {
        super(component);
        this.targetCategory = targetCategory;
        this.percent = percent;
    }

    @Override
    public int priceOf(Product product) {
        int base = super.priceOf(product);
        if (product.getCategory().equalsIgnoreCase(targetCategory)) {
            return Math.round(base * (100 - percent) / 100f);
        }
        return base;
    }
}
