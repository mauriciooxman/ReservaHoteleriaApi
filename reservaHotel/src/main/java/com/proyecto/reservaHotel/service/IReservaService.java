package com.proyecto.reservaHotel.service;


import com.proyecto.reservaHotel.model.Reserva;
import org.springframework.stereotype.Service;

import java.util.List;


public interface IReservaService {
    public List<Reserva> listaReservas();
    public Reserva guardarReserva(Reserva reserva);
    public void borrarReserva(Long id);
    public Reserva editarReserva(Long id, Reserva reserva);

}
