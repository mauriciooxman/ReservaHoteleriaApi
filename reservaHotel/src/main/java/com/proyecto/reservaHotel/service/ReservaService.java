package com.proyecto.reservaHotel.service;

import com.proyecto.reservaHotel.model.Reserva;
import com.proyecto.reservaHotel.repository.ReservaRepository;
import com.proyecto.reservaHotel.service.strategy.PrecioStrategy;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class ReservaService implements IReservaService {
    public final ReservaRepository reservaRepository;
    private final Map<String, PrecioStrategy> estrategiasPrecio;

    public ReservaService(ReservaRepository reservaRepository, Map<String, PrecioStrategy> estrategiasPrecio) {
        this.reservaRepository = reservaRepository;
        this.estrategiasPrecio = estrategiasPrecio;
    }



    @Override
    public List<Reserva> listaReservas() {
        List<Reserva> listaReservas = reservaRepository.findAll();
        return listaReservas;
    }

    @Override
    public Reserva guardarReserva(Reserva reserva) {
        calcularPrecio(reserva);
        return reservaRepository.save(reserva);
    }

    @Override
    public void borrarReserva(Long id) {
        reservaRepository.deleteById(id);
    }

    @Override
    public Reserva editarReserva(Long id, Reserva reserva) {
        Reserva ReservaExistente = reservaRepository.findById(id).orElse(null);
        if (ReservaExistente != null) {
            ReservaExistente.setHuesped(reserva.getHuesped());
            ReservaExistente.setNoches(reserva.getNoches());
            ReservaExistente.setPrecioTotal(reserva.getPrecioTotal());
            ReservaExistente.setTipoHabitacion(reserva.getTipoHabitacion());

        }
        return reservaRepository.save(ReservaExistente);

    }
  private void calcularPrecio(Reserva reserva){
        String tipoReserva = reserva.getTipoHabitacion().toUpperCase();
        PrecioStrategy estrategia = estrategiasPrecio.get(tipoReserva);
        if(estrategia == null){
            throw new IllegalArgumentException("Tipo de hablitacion invalido" + tipoReserva);
        }
        double precioFinal = estrategia.calcular(reserva.getNoches());
        reserva.setPrecioTotal(precioFinal);
  }
}