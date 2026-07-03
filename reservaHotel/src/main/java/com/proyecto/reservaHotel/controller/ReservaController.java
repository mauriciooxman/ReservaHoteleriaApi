package com.proyecto.reservaHotel.controller;


import com.proyecto.reservaHotel.model.Reserva;
import com.proyecto.reservaHotel.service.ReservaService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin("*")
@RequestMapping("/reservas")
public class ReservaController {

public final ReservaService reservaService;

    public ReservaController(ReservaService reservaService) {
        this.reservaService = reservaService;
    }

    @GetMapping
    public ResponseEntity<List<Reserva>>listaReservas(){
        List<Reserva>listaReservas = reservaService.listaReservas();
        return new ResponseEntity<>(listaReservas, HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<Reserva>guardarReservas(@RequestBody Reserva reserva){
        Reserva guardarReserva = reservaService.guardarReserva(reserva);
        return new ResponseEntity<>(guardarReserva, HttpStatus.CREATED);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Reserva>borrarReserva(@PathVariable Long id){
        reservaService.borrarReserva(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @PutMapping("{id}")
    public ResponseEntity<Reserva>editarReserva(@PathVariable Long id, @RequestBody Reserva reserva) {
        Reserva reservaActualizada = reservaService.editarReserva(id, reserva);
        if (reservaActualizada != null) {
            return new ResponseEntity<>(HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);


    }



}
