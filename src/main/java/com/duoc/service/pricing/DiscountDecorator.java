package com.duoc.service.pricing;


import com.duoc.model.Product;

public abstract class DiscountDecorator implements Component {
    protected final Component component;

    public DiscountDecorator(Component component) {
        this.component = component;
    }

    @Override
    public int priceOf(Product product) {
        return component.priceOf(product);
    }
}
