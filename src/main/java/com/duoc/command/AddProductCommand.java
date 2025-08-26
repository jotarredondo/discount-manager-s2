package com.duoc.command;

import com.duoc.discount.Component;
import com.duoc.model.CartItem;

public class AddProductCommand implements Command {

    private final CartItem cart;
    private final Component product;

    public AddProductCommand(CartItem cart, Component product) {
        this.cart = cart;
        this.product = product;
    }

    @Override
    public void ejecutar() {
        cart.addProduct(product);
        System.out.println("Producto agregado: " + product.getName());
    }
}
