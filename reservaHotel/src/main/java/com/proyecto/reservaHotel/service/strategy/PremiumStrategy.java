package com.proyecto.reservaHotel.service.strategy;

import org.springframework.stereotype.Component;

@Component("PREMIUM")
public class PremiumStrategy implements PrecioStrategy{
    @Override
    public double calcular(int noches) {
        return noches * 200;
    }
}
