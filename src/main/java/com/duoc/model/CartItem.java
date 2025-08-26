package com.duoc.model;


import com.duoc.discount.Component;
import com.duoc.manager.DiscountManager;

import java.util.ArrayList;
import java.util.List;

public class CartItem {
    private final List<Component> products = new ArrayList<>();

    public void addProduct(Component product) {
        products.add(product);
    }

    public void removeProduct(Component product) {
        products.remove(product);
    }

    public List<Component> getProducts() {
        return products;
    }

    public int getTotalWithoutDiscount() {
        return products.stream()
                .mapToInt(Component::getPrice)
                .sum();
    }

    public int getTotalWithDiscount(DiscountManager manager) {
        return products.stream()
                .map(manager::applyDecorators)
                .mapToInt(Component::getPrice)
                .sum();
    }
}
