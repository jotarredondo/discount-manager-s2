package com.duoc.discount;

public class DiscountVipDecorator extends DiscountDecorator {

    private final int porcentaje;

    public DiscountVipDecorator(Component component, int porcentaje) {
        super(component);
        this.porcentaje = porcentaje;
    }

    public int getPorcentaje() {
        return porcentaje;
    }

    @Override
    public int getPrice() {
        int price = component.getPrice();
        return price - (price * porcentaje / 100);
    }
}
