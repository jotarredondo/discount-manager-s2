package com.duoc.command;

import com.duoc.manager.DiscountManager;

public class ApplyVipDiscountCommand implements Command {

    private final DiscountManager manager;
    private final int porcentaje;

    public ApplyVipDiscountCommand(DiscountManager manager, int porcentaje) {
        this.manager = manager;
        this.porcentaje = porcentaje;
    }

    @Override
    public void ejecutar() {
        manager.addVipDiscount(porcentaje);
    }
}
