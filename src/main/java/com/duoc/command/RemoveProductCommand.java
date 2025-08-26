package com.duoc.command;

import com.duoc.discount.Component;
import com.duoc.model.CartItem;

public class RemoveProductCommand implements Command{

    private final CartItem cart;
    private final Component product;

    public RemoveProductCommand(CartItem cart, Component product) {
        this.cart = cart;
        this.product = product;
    }

    @Override
    public void ejecutar() {
        cart.removeProduct(product);
        System.out.println("Producto eliminado: " + product.getName());
    }
}
