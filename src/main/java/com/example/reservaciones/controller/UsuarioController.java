package com.example.reservaciones.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.reservaciones.DTO.UsuarioDTO;
import com.example.reservaciones.entity.Reserva;
import com.example.reservaciones.service.UsuarioService;

import jakarta.persistence.EntityNotFoundException;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/usuarios")
@CrossOrigin(origins = "*")
public class UsuarioController {

    @Autowired
    private UsuarioService service;

    @GetMapping()
    public ResponseEntity<List<UsuarioDTO>> getUsuarios() {
        List<UsuarioDTO> usuarios = service.getUsuarios();
        return ResponseEntity.ok(usuarios);
    }

    @GetMapping("/{id}")
    public ResponseEntity<UsuarioDTO> getUsuarioById(@PathVariable Integer id) {
        UsuarioDTO usuario = service.getUserById(id);
        if (usuario == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(usuario);
    }

    @PostMapping("/actualizar")
    public ResponseEntity<String> saveUsuario(@Valid @RequestBody UsuarioDTO usuario) {
        return ResponseEntity.ok(service.saveUsuario(usuario));
    }

    // LLama al service, si el service devuelve que ya esta registrado devuelve un
    // error en la peticion HTTP y devuelve el string de error en el body, sino
    // devuelve el string de que lo registro correctamente
    @PostMapping("/registrar")
    public ResponseEntity<String> registrar(@Valid @RequestBody UsuarioDTO usuarioDTO) {
        String result = service.registerCliente(usuarioDTO);
        if (result.equals("ya se encuentra registrado")) {
            return ResponseEntity.status(409).body(result);
        }
        return ResponseEntity.status(201).body(result);
    }

    // LLama al service, si del service devuelve el error el codigo lo atrapa y
    // devuelve un 404
    // El response entity es un ANY para que pueda devolver el String de error o
    // para que pueda devolver las reservas
    @GetMapping("/reservas/{id}")
    public ResponseEntity<?> obtenerReservas(@PathVariable Integer id) {
        try {
            List<Reserva> reservas = service.getReservasUser(id);
            return ResponseEntity.ok(reservas);
        } catch (EntityNotFoundException e) {
            return ResponseEntity.status(404).body(e.getMessage());
        }
    }

    record LoginReq(String email, String password) {}

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginReq req) {
        try {
            UsuarioDTO usuario = service.login(req.email(), req.password());
            return ResponseEntity.ok(usuario);
        } catch (Exception e) {
            if ("No se encontro un usuario con este email".equals(e.getMessage())) {
                return ResponseEntity.status(404).body(e.getMessage());
            }
            return ResponseEntity.status(401).body(e.getMessage());
        }
    }
    
}
