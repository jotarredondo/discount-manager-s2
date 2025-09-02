package com.duoc.command;

import com.duoc.model.Product;
import com.duoc.model.CartItem;
import java.util.List;

public class AddProductCommand implements Command {
    private final List<CartItem> cart;
    private final Product product;
    private final int quantity;

    public AddProductCommand(List<CartItem> cart, Product product, int quantity) {
        this.cart = cart;
        this.product = product;
        this.quantity = quantity;
    }

    @Override
    public void ejecutar() {
        for (CartItem item : cart) {
            if (item.getProduct().getName().equals(product.getName())) {
                item.increaseQuantity(quantity);
                return;
            }
        }
        cart.add(new CartItem(product, quantity));
    }
}
