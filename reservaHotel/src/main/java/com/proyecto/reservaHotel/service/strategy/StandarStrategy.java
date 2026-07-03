package com.proyecto.reservaHotel.service.strategy;


import org.springframework.stereotype.Component;

@Component("ESTANDAR")
public class StandarStrategy implements PrecioStrategy{
    @Override
    public double calcular(int noches) {
        return noches * 75;
    }
}
