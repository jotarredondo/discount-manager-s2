package com.duoc.view;

public class DiscountView {
    public void showAppliedDiscount(int price, String productName) {
        System.out.printf("✅ Precio con descuento aplicado a %s: $%d\n", productName, price);
    }

    public void showNotFound(String productName) {
        System.out.println("❌ Producto no encontrado: " + productName);
    }
}
