package com.example.reservaciones.service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.reservaciones.DTO.HospedajeDTO;
import com.example.reservaciones.entity.Hospedaje;
import com.example.reservaciones.entity.Reserva;
import com.example.reservaciones.entity.Usuario;
import com.example.reservaciones.repository.HospedajeRepository;
import com.example.reservaciones.repository.UsuarioRepository;

import jakarta.persistence.EntityNotFoundException;

@Service
public class HospedajeService {

    private final HospedajeRepository repoHospedaje;
    private final UsuarioRepository repoUsuario;

    public HospedajeService(HospedajeRepository repoHospedaje,
                            UsuarioRepository repoUsuario) {
        this.repoHospedaje = repoHospedaje;
        this.repoUsuario = repoUsuario;
    }

    public HospedajeDTO getHospedajeById(Integer id) {
        return repoHospedaje.findById(id).map(this::toDTO).orElse(null);
    }

    public List<HospedajeDTO> getListHospedaje() {
        List<Hospedaje> hospedajes = repoHospedaje.findAll();
        List<HospedajeDTO> usuariosDTO = new ArrayList<>();
        for (Hospedaje h : hospedajes) {
            usuariosDTO.add(toDTO(h));
        }
        return usuariosDTO;
    }

    public String saveHospedaje(HospedajeDTO dto) {
        if (dto.getId() == null) {
            return "Falta id del hospedaje";
        }
        return repoHospedaje.findById(dto.getId()).map(hospedaje -> {
            hospedaje.setDescripcion(dto.getDescripcion());
            hospedaje.setPrecioPorNoche(dto.getPrecioPorNoche());
            hospedaje.setNombre(dto.getNombre());
            hospedaje.setCiudad(dto.getCiudad());
            hospedaje.setImagen(dto.getImagen());
            hospedaje.setPais(dto.getPais());
            hospedaje.setReservas(dto.getReservas());
            hospedaje.setTipoHospedaje(dto.getTipoHospedaje());
            hospedaje.setFechaModificacion(LocalDateTime.now());
            repoHospedaje.save(hospedaje);
            return "El hospedaje se actualizo con exito";
        }).orElse("No se encontro el hospedaje");
    }

    // ============= REGISTRAR HOSPEDAJE (USADO POR EL FRONT) =============
    public String registrarHospedaje(HospedajeDTO dto) {

        // ¿ya existe con ese nombre?
        if (repoHospedaje.findByNombre(dto.getNombre()).isPresent()) {
            return "El hospedaje ya existe";
        }

        String error = validarHospedaje(dto);
        if (error != null) {
            return error;
        }

        if (dto.getId_usuario() == null) {
            return "Debe indicar el id del usuario duenio del hospedaje";
        }

        // Buscamos el usuario dueño
        Usuario usuario = repoUsuario.findById(dto.getId_usuario())
                .orElseThrow(() -> new EntityNotFoundException("Usuario no encontrado"));

        Hospedaje hospedaje = new Hospedaje();
        hospedaje.setNombre(dto.getNombre());
        hospedaje.setDescripcion(dto.getDescripcion());
        hospedaje.setPrecioPorNoche(dto.getPrecioPorNoche());
        hospedaje.setCiudad(dto.getCiudad());
        hospedaje.setImagen(dto.getImagen());
        hospedaje.setPais(dto.getPais());
        hospedaje.setTipoHospedaje(dto.getTipoHospedaje());

        // campos que antes no seteabas
        hospedaje.setCapacidad_maxima(dto.getCapacidad_maxima());
        hospedaje.setAdmite_mascotas(dto.getAdmite_mascotas());

        // direccion nunca puede ir vacía por el @NotBlank
        String dir = dto.getDireccion();
        if (dir == null || dir.isBlank()) {
            dir = "Sin dirección";
        }
        hospedaje.setDireccion(dir);

        hospedaje.setFechaCreacion(LocalDateTime.now());
        hospedaje.setUsuario(usuario);

        repoHospedaje.save(hospedaje);
        return "El hospedaje fue creado con exito";
    }

    public List<Reserva> getReservasHospedaje(Integer id) {
        HospedajeDTO hospedaje = getHospedajeById(id);
        if (hospedaje == null) {
            throw new EntityNotFoundException("Hospedaje no encontrado");
        }
        return hospedaje.getReservas();
    }

    public String deleteHospedaje(Integer id) {
        Optional<Hospedaje> hospedaje = repoHospedaje.findById(id);
        if (hospedaje.isPresent()) {
            repoHospedaje.deleteById(id);
            return "El hospedaje fue borrado";
        }
        return "No se encontro el hospedaje";
    }

    public List<HospedajeDTO> listarPorUsuario(Integer idUsuario) {
        return repoHospedaje.findByUsuario_Id(idUsuario)
                .stream().map(this::toDTO).toList();
    }

    // ================== MAPPER ==================
    private HospedajeDTO toDTO(Hospedaje hospedaje) {
        if (hospedaje == null)
            return null;
        HospedajeDTO dto = new HospedajeDTO();
        dto.setId(hospedaje.getId());
        dto.setNombre(hospedaje.getNombre());
        dto.setDescripcion(hospedaje.getDescripcion());
        dto.setImagen(hospedaje.getImagen());
        dto.setPrecioPorNoche(hospedaje.getPrecioPorNoche());
        dto.setFechaCreacion(hospedaje.getFechaCreacion());
        dto.setFechaModificacion(hospedaje.getFechaModificacion());
        dto.setTipoHospedaje(hospedaje.getTipoHospedaje());
        dto.setCiudad(hospedaje.getCiudad());
        dto.setPais(hospedaje.getPais());
        dto.setReservas(hospedaje.getReservas());
        dto.setAdmite_mascotas(hospedaje.getAdmite_mascotas());
        dto.setDireccion(hospedaje.getDireccion());
        dto.setCapacidad_maxima(hospedaje.getCapacidad_maxima());

        if (hospedaje.getUsuario() != null) {
            dto.setId_usuario(hospedaje.getUsuario().getId());
        }

        return dto;
    }

    // ================== VALIDACIÓN SIMPLE ==================
    private String validarHospedaje(HospedajeDTO hospedaje) {

        if (hospedaje.getPrecioPorNoche() == null || hospedaje.getPrecioPorNoche().signum() < 0) {
            return "Precio por noche invalido";
        }

        if (hospedaje.getNombre() == null || hospedaje.getNombre().isBlank()) {
            return "El nombre no puede estar vacio";
        }

        if (hospedaje.getTipoHospedaje() == null || hospedaje.getTipoHospedaje().isBlank()) {
            return "El tipo de hospedaje no puede ser null";
        }

        if (hospedaje.getCiudad() == null || hospedaje.getCiudad().isBlank()) {
            return "La ciudad no puede estar vacia";
        }

        if (hospedaje.getPais() == null || hospedaje.getPais().isBlank()) {
            return "El pais no puede estar vacio";
        }
        return null;
    }

}
