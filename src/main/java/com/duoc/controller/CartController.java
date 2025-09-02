package com.duoc.controller;

import com.duoc.command.AddProductCommand;
import com.duoc.command.RemoveProductCommand;
import com.duoc.model.CartItem;
import com.duoc.model.Product;
import com.duoc.service.DiscountManager;

import java.util.ArrayList;
import java.util.List;

public class CartController {
    private final List<CartItem> cart = new ArrayList<>();

    public void addProduct(Product p, int qty) {
        new AddProductCommand(cart, p, qty).ejecutar();
    }

    public void removeProduct(String name) {
        new RemoveProductCommand(cart, name).ejecutar();
    }

    public List<CartItem> getCartItems() {
        return cart;
    }

    public int getTotal() {
        return cart.stream().mapToInt(CartItem::getTotalPrice).sum();
    }

    public void clear() {
        cart.clear();
    }

    public int getTotalWithDiscounts() {
        DiscountManager manager = DiscountManager.getInstance();
        return cart.stream()
                .mapToInt(item -> manager.getPrice(item.getProduct()) * item.getQuantity())
                .sum();
    }
}
