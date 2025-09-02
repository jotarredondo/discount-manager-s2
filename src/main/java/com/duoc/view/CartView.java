package com.duoc.view;

import com.duoc.model.CartItem;
import com.duoc.service.DiscountManager;

import java.util.List;

public class CartView {
    public void showCart(List<CartItem> items) {
        DiscountManager manager = DiscountManager.getInstance();

        System.out.println("\n🛒 Carrito de compras:");
        if (items.isEmpty()) {
            System.out.println("(vacío)");
            return;
        }

        for (CartItem item : items) {
            int unitPrice = manager.getPrice(item.getProduct());
            int total = unitPrice * item.getQuantity();
            System.out.printf("- %s x%d = $%d (c/u $%d)\n",
                    item.getProduct().getName(),
                    item.getQuantity(),
                    total,
                    unitPrice);
        }
    }

    public void showTotal(int total) {
        System.out.println("💰 Total: $" + total);
    }
}
