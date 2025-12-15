package com.example.reservaciones.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.reservaciones.DTO.HospedajeDTO;
import com.example.reservaciones.entity.Reserva;
import com.example.reservaciones.service.HospedajeService;

import jakarta.persistence.EntityNotFoundException;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/hospedaje")
@CrossOrigin(origins = "*")
public class HospedajeController {

    @Autowired
    HospedajeService service;

    // 🔹 Nuevo: lista TODOS los hospedajes (lo usa el huésped)
    @GetMapping("/todos")
    public ResponseEntity<List<HospedajeDTO>> listarTodos() {
        return ResponseEntity.ok(service.getListHospedaje());
    }

    @GetMapping
    public List<HospedajeDTO> getHospedajes() {
        return service.getListHospedaje();
    }

    @GetMapping("/{id}")
    public ResponseEntity<HospedajeDTO> getHospedaje(@PathVariable Integer id) {
        HospedajeDTO hospedaje = service.getHospedajeById(id);
        if (hospedaje == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(hospedaje);
    }

    @PostMapping("/registrar")
    public ResponseEntity<String> registrarHospedaje(@Valid @RequestBody HospedajeDTO hospedaje) {
        String respuesta = service.registrarHospedaje(hospedaje);
        if (respuesta.equals("El hospedaje fue creado con exito")) {
            return ResponseEntity.status(201).body(respuesta);
        }
        return ResponseEntity.unprocessableEntity().body(respuesta);
    }

    // El response entity es un ANY para que pueda devolver el String de error
    // o para que pueda devolver las reservas
    @GetMapping("/reservas/{id}")
    public ResponseEntity<?> getReservasHospedaje(@PathVariable Integer id) {
        try {
            List<Reserva> reservas = service.getReservasHospedaje(id);
            return ResponseEntity.ok(reservas);
        } catch (EntityNotFoundException e) {
            return ResponseEntity.status(404).body(e.getMessage());
        }
    }

    @PostMapping("/actualizar")
    public ResponseEntity<String> actualizarHospedaje(@Valid @RequestBody HospedajeDTO dto) {
        String respuesta = service.saveHospedaje(dto);

        // 🔹 Ajustado para que coincida con los mensajes del service
        return switch (respuesta) {
            case "El hospedaje se actualizo con exito" -> ResponseEntity.ok(respuesta); // 200 OK
            case "No se encontro el hospedaje" -> ResponseEntity.notFound().build();   // 404
            case "Falta id del hospedaje" -> ResponseEntity.badRequest().body(respuesta); // 400
            default -> ResponseEntity.unprocessableEntity().body(respuesta);            // 422
        };
    }

    @DeleteMapping("/borrar/{id}")
    public ResponseEntity<String> deleteHospedaje(@PathVariable Integer id) {
        String respuesta = service.deleteHospedaje(id);
        if (respuesta.equals("El hospedaje fue borrado")) {
            return ResponseEntity.status(204).body(respuesta);
        }
        return ResponseEntity.status(404).body(respuesta);
    }

    @GetMapping("/usuario/{idUsuario}")
    public ResponseEntity<List<HospedajeDTO>> listarDelHost(@PathVariable Integer idUsuario) {
        return ResponseEntity.ok(service.listarPorUsuario(idUsuario));
    }
}
