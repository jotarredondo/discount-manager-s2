package com.duoc.model;

import com.duoc.discount.Component;

public class Product implements Component {
    private final String name;
    private final String category;
    private final int price;

    public Product(String name, String category, int price) {
        this.name = name;
        this.category = category;
        this.price = price;
    }

    @Override public String getName() { return name; }
    @Override public String getCategory() { return category; }
    @Override public int getPrice() { return price; }
}
