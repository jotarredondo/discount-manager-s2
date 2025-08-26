package com.duoc.manager;

import com.duoc.discount.Component;
import com.duoc.discount.DiscountSeasonalDecorator;
import com.duoc.discount.DiscountVipDecorator;

import java.util.ArrayList;
import java.util.List;

public class DiscountManager {

    private static DiscountManager instance;

    private final List<DiscountRule> activeDiscounts = new ArrayList<>();

    private DiscountManager() {}

    public static DiscountManager getInstance() {
        if (instance == null) {
            instance = new DiscountManager();
        }
        return instance;
    }

    // Agrega un descuento activo
    public void addSeasonalDiscount(int porcentaje) {
        activeDiscounts.add(new DiscountRule("seasonal", porcentaje));
    }

    public void addVipDiscount(int porcentaje) {
        activeDiscounts.add(new DiscountRule("vip", porcentaje));
    }

    public void clearDiscounts() {
        activeDiscounts.clear();
    }

    // Aplica los descuentos en tiempo real sobre cualquier producto
    public Component applyDecorators(Component component) {
        Component wrapped = component;

        for (DiscountRule rule : activeDiscounts) {
            if (rule.type.equals("seasonal")) {
                wrapped = new DiscountSeasonalDecorator(wrapped, rule.porcentaje);
            } else if (rule.type.equals("vip")) {
                wrapped = new DiscountVipDecorator(wrapped, rule.porcentaje);
            }
        }
        return wrapped;
    }

    // Clase interna para representar descuentos activos
    private static class DiscountRule {
        String type;
        int porcentaje;

        public DiscountRule(String type, int porcentaje) {
            this.type = type;
            this.porcentaje = porcentaje;
        }
    }
}
