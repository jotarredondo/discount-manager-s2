package com.duoc.model;

import java.util.ArrayList;
import java.util.List;

public class Order {
    private final List<CartItem> items = new ArrayList<>();

    public void addItem(CartItem item) {
        items.add(item);
    }

    public List<CartItem> getItems() {
        return items;
    }

    public int getTotal() {
        return items.stream().mapToInt(CartItem::getTotalPrice).sum();
    }
}
