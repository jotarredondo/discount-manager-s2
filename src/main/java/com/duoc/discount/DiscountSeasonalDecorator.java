package com.duoc.discount;

public class DiscountSeasonalDecorator extends DiscountDecorator  {

    private final int porcentaje;

    public DiscountSeasonalDecorator(Component component, int porcentaje) {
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
