package com.duoc.command;

import com.duoc.model.CartItem;
import java.util.Iterator;
import java.util.List;

public class RemoveProductCommand implements Command {
    private final List<CartItem> cart;
    private final String productName;

    public RemoveProductCommand(List<CartItem> cart, String productName) {
        this.cart = cart;
        this.productName = productName;
    }

    @Override
    public void ejecutar() {
        Iterator<CartItem> iterator = cart.iterator();
        while (iterator.hasNext()) {
            CartItem item = iterator.next();
            if (item.getProduct().getName().equals(productName)) {
                iterator.remove();
                return;
            }
        }
    }
}
