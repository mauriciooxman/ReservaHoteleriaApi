package com.proyecto.reservaHotel.service.strategy;


import org.springframework.stereotype.Component;

@Component("SUITE")
public class SuiteStrategy implements PrecioStrategy{
    @Override
    public double calcular(int noches) {
        return (noches * 120.0) + 30;
    }
}
