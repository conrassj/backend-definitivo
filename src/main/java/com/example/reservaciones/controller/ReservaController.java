package com.example.reservaciones.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.reservaciones.DTO.ReservaDTO;
import com.example.reservaciones.entity.Reserva;
import com.example.reservaciones.service.ReservaService;

import jakarta.persistence.EntityNotFoundException;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/reservas")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class ReservaController {

    private final ReservaService reservaService;

    // Crear reserva
    @PostMapping("/reservar")
    public ResponseEntity<String> crearReserva(@Valid @RequestBody ReservaDTO reserva) {
        String respuesta = reservaService.reservar(reserva);
        if (respuesta.equals("La reserva se ha realizado con exito")) {
            return ResponseEntity.status(201).body(respuesta);
        } else {
            return ResponseEntity.unprocessableEntity().body(respuesta);
        }
    }

    // Actualizar reserva
    // El response entity es un ANY para que pueda devolver el String de error o
    // para que pueda devolver la reserva
    @PutMapping("/actualizar")
    public ResponseEntity<?> actualizarReserva(@Valid @RequestBody ReservaDTO reserva) {
        try {
            Reserva actualizada = reservaService.actualizarReserva(reserva);
            return ResponseEntity.ok(actualizada);
        } catch (EntityNotFoundException e) {
            return ResponseEntity.status(404).body(e.getMessage());
        }
    }

    // Cancelar (eliminar) reserva
    @DeleteMapping("/borrar/{id}")
    public ResponseEntity<Void> cancelarReserva(@PathVariable Integer id) {
        reservaService.cancelarReserva(id);
        return ResponseEntity.noContent().build();
    }

    // Ver reservas de un usuario
    // Devuelve las reservas en DTO
    @GetMapping("/usuario/{idUsuario}")
    public ResponseEntity<List<ReservaDTO>> getReservasByUsuario(@PathVariable Integer idUsuario) {
        return ResponseEntity.ok(reservaService.obtenerReservasPorUsuario(idUsuario));
    }
}
