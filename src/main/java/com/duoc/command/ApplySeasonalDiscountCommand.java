package com.duoc.command;

import com.duoc.discount.Component;
import com.duoc.discount.DiscountSeasonalDecorator;
import com.duoc.manager.DiscountManager;

public class ApplySeasonalDiscountCommand implements Command {

    private final DiscountManager manager;
    private final int porcentaje;

    public ApplySeasonalDiscountCommand(DiscountManager manager, int porcentaje) {
        this.manager = manager;
        this.porcentaje = porcentaje;
    }

    @Override
    public void ejecutar() {
        manager.addSeasonalDiscount(porcentaje);
    }
}