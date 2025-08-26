package com.duoc.discount;


public abstract class DiscountDecorator implements Component {

    protected final Component component;

    protected DiscountDecorator(Component component) {
        this.component = component;
    }

    @Override
    public String getName() { return component.getName(); }

    @Override
    public String getCategory() { return component.getCategory(); }

    @Override
    public int getPrice() {
        return component.getPrice();
    }

}
