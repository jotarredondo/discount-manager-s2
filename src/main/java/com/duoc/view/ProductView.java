package com.duoc.view;

import com.duoc.model.Product;

import java.util.List;

public class ProductView {
    public void showAll(List<Product> products) {
        System.out.println("\n📦 Productos disponibles:");
        for (Product p : products) {
            System.out.printf("- %s (%s): $%d\n", p.getName(), p.getCategory(), p.getPrice());
        }
    }
}
