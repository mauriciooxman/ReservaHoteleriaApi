package com.proyecto.reservaHotel.repository;

import com.proyecto.reservaHotel.model.Reserva;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ReservaRepository extends JpaRepository<Reserva, Long> {
}
