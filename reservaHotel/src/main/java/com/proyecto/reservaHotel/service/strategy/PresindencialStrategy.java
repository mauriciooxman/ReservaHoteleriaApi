package com.proyecto.reservaHotel.service.strategy;

import org.springframework.stereotype.Component;

@Component("PRESIDENCIAL")
public class PresindencialStrategy implements PrecioStrategy{
    @Override
    public double calcular(int noches) {
        return noches *1000;
    }
}
