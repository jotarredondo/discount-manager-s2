package com.duoc;

import com.duoc.command.AddProductCommand;
import com.duoc.command.ApplySeasonalDiscountCommand;
import com.duoc.command.ApplyVipDiscountCommand;
import com.duoc.command.Invoker;
import com.duoc.manager.DiscountManager;
import com.duoc.model.CartItem;
import com.duoc.model.Product;


public class Main {
    public static void main(String[] args) {

        // Creación de productos
        Product polera = new Product("Polera básica", "ROPA", 10000);
        Product jeans  = new Product("Jeans slim", "ROPA", 20000);
        Product zapatillas = new Product("Zapatillas running", "ZAPATOS", 50000);

        // Crear carrito
        CartItem cart = new CartItem();
        DiscountManager manager = DiscountManager.getInstance();
        manager.clearDiscounts();

        // Invoker
        Invoker invoker = new Invoker();

        // Comandos para agregar productos
        invoker.addCommand(new AddProductCommand(cart, polera));
        invoker.addCommand(new AddProductCommand(cart, jeans));
        invoker.addCommand(new AddProductCommand(cart, zapatillas));

        // Comandos para aplicar descuentos
        invoker.addCommand(new ApplySeasonalDiscountCommand(manager, 10));
        invoker.addCommand(new ApplyVipDiscountCommand(manager, 20));

        // Ejecutar todos los comandos
        invoker.ejecutarComandos();

        // Mostrar detalle de cada producto
        System.out.println("========= Detalle de productos =========");
        for (var p : cart.getProducts()) {
            int precioBase = p.getPrice();
            int precioConDescuento = manager.applyDecorators(p).getPrice();
            System.out.println(p.getName() + " | Base: " + precioBase + " | Con descuento: " + precioConDescuento);
        }

        // Mostrar totales
        System.out.println("---------------------------------------");
        System.out.println("Total sin descuentos: " + cart.getTotalWithoutDiscount() + " CLP");
        System.out.println("Total con descuentos: " + cart.getTotalWithDiscount(manager) + " CLP");
        System.out.println("=======================================");
    }

}