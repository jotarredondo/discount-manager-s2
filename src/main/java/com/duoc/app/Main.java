package com.duoc.app;

import com.duoc.controller.CartController;
import com.duoc.controller.DiscountController;
import com.duoc.controller.ProductController;
import com.duoc.model.Product;
import com.duoc.view.CartView;
import com.duoc.view.DiscountView;
import com.duoc.view.ProductView;
import java.util.Scanner;

import static com.duoc.utils.Util.mostrarMenu;


public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int opcion;

        ProductController productController = new ProductController();
        CartController cartController = new CartController();
        DiscountController discountController = new DiscountController();

        ProductView productView = new ProductView();
        CartView cartView = new CartView();
        DiscountView discountView = new DiscountView();

        productController.addProduct(new Product("Polera", "ROPA", 10000));
        productController.addProduct(new Product("Zapatillas", "ZAPATOS", 50000));
        productController.addProduct(new Product("Lentes", "ACCESORIOS", 25000));

        do {
            mostrarMenu();
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1 -> productView.showAll(productController.getAllProducts());

                case 2 -> {
                    System.out.print("Nombre del producto: ");
                    String nombre = sc.nextLine();
                    Product p = productController.getByName(nombre);
                    if (p == null) {
                        discountView.showNotFound(nombre);
                        break;
                    }
                    System.out.print("Cantidad: ");
                    int qty = sc.nextInt();
                    sc.nextLine();
                    cartController.addProduct(p, qty);
                    System.out.println("✅ Producto agregado al carrito.");
                }

                case 3 -> {
                    cartView.showCart(cartController.getCartItems());
                    cartView.showTotal(cartController.getTotalWithDiscounts());
                }

                case 4 -> {
                    System.out.println("Tipo de descuento:");
                    System.out.println("1. Porcentaje general");
                    System.out.println("2. Por categoría");
                    System.out.print("Opción: ");
                    String tipo = sc.nextLine();

                    if (tipo.equals("1")) {
                        System.out.print("Porcentaje: ");
                        int percent = sc.nextInt(); sc.nextLine();
                        discountController.applyPercentage(percent);
                        System.out.println("✅ Descuento general aplicado.");
                    } else if (tipo.equals("2")) {
                        System.out.print("Categoría (ROPA/ZAPATOS/ACCESORIOS): ");
                        String cat = sc.nextLine();
                        System.out.print("Porcentaje: ");
                        int percent = sc.nextInt(); sc.nextLine();
                        discountController.applyCategory(cat, percent);
                        System.out.println("✅ Descuento por categoría aplicado.");
                    } else {
                        System.out.println("❌ Opción inválida.");
                    }
                }

                case 5 -> {
                    System.out.print("Nombre del producto: ");
                    String nombre = sc.nextLine();
                    int precio = discountController.getDiscountedPrice(nombre, productController);
                    if (precio == -1) {
                        discountView.showNotFound(nombre);
                    } else {
                        discountView.showAppliedDiscount(precio, nombre);
                    }
                }

                case 6 -> {
                    discountController.resetDiscounts();
                    System.out.println("🧹 Descuentos limpiados.");
                }

                case 7 -> System.out.println("👋 Saliendo del programa...");

                default -> System.out.println("❌ Opción no válida.");
            }
        } while (opcion != 7);

        sc.close();
    }
}