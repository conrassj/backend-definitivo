package com.example.reservaciones.service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.reservaciones.DTO.ReservaDTO;
import com.example.reservaciones.entity.Hospedaje;
import com.example.reservaciones.entity.Reserva;
import com.example.reservaciones.entity.Usuario;
import com.example.reservaciones.repository.HospedajeRepository;
import com.example.reservaciones.repository.ReservaRepository;
import com.example.reservaciones.repository.UsuarioRepository;

import jakarta.persistence.EntityNotFoundException;

@Service
public class ReservaService {
    private final ReservaRepository repoReserva;
    private final UsuarioRepository repoUsuario;
    private final HospedajeRepository repoHospedaje;

    public ReservaService(ReservaRepository repoReserva, UsuarioRepository repoUsuario,
            HospedajeRepository repoHospedaje) {
        this.repoHospedaje = repoHospedaje;
        this.repoUsuario = repoUsuario;
        this.repoReserva = repoReserva;
    }

    public String reservar(ReservaDTO reservaDTO) {
        Usuario usuario = repoUsuario.findById(reservaDTO.getIdUsuario())
                .orElseThrow(() -> new EntityNotFoundException("No se encontro al usuario de la reserva"));
        Hospedaje hospedaje = repoHospedaje.findById(reservaDTO.getIdHospedaje())
                .orElseThrow(() -> new EntityNotFoundException("No se encontro el hospedaje de la reserva"));
        if (validarReserva(reservaDTO) != null) {
            return validarReserva(reservaDTO);
        }
        Reserva reserva = new Reserva();
        reserva.setUsuario(usuario);
        reserva.setHospedaje(hospedaje);
        reserva.setFechaCheckIn(reservaDTO.getFechaCheckIn());
        reserva.setFechaCheckOut(reservaDTO.getFechaCheckOut());
        reserva.setCantNinos(reservaDTO.getCantNinos());
        reserva.setCantAdultos(reservaDTO.getCantAdultos());
        reserva.setCantBebes(reservaDTO.getCantBebes());
        reserva.setCantMascotas(reservaDTO.getCantMascotas());
        reserva.setImporte_total(calcularPrecioPorNoche(reserva));
        repoReserva.save(reserva);
        return "La reserva se ha realizado con exito";
    }

    // Trae un DTO y lo pasa a una reserva,
    public Reserva actualizarReserva(ReservaDTO reservaDTO) {
        Reserva reserva = repoReserva.findById(reservaDTO.getId())
                .orElseThrow(() -> new EntityNotFoundException("Reserva no encontrada"));

        reserva.setFechaCheckIn(reservaDTO.getFechaCheckIn());
        reserva.setFechaCheckOut(reservaDTO.getFechaCheckOut());
        reserva.setCantNinos(reservaDTO.getCantNinos());
        reserva.setCantAdultos(reservaDTO.getCantAdultos());
        reserva.setCantBebes(reservaDTO.getCantBebes());
        reserva.setCantMascotas(reservaDTO.getCantMascotas());
        reserva.setImporte_total(calcularPrecioPorNoche(reserva));
        reserva.setFechaModificacion(LocalDateTime.now());

        return repoReserva.save(reserva);
    }

    public void cancelarReserva(Integer idReserva) {
        if (!repoReserva.existsById(idReserva)) {
            throw new EntityNotFoundException("Reserva no encontrada");
        }
        repoReserva.deleteById(idReserva);
    }

    public List<ReservaDTO> obtenerReservasPorUsuario(Integer idUsuario) {
        List<Reserva> reservas = repoReserva.findByUsuario_Id(idUsuario);
        List<ReservaDTO> reservasDTO = new ArrayList<>();
        for (Reserva reserva : reservas) {
            reservasDTO.add(toDTO(reserva));
        }
        return reservasDTO;
    }

    private BigDecimal calcularPrecioPorNoche(Reserva reserva) {
        LocalDate checkIn = reserva.getFechaCheckIn();
        LocalDate checkOut = reserva.getFechaCheckOut();
        long noches = ChronoUnit.DAYS.between(checkIn, checkOut);
        BigDecimal precio = reserva.getHospedaje().getPrecioPorNoche();
        return precio.multiply(BigDecimal.valueOf(noches));
    }

    private String validarReserva(ReservaDTO dto) {
        if (dto == null)
            return "body invalido";

        Optional<Usuario> usuario = repoUsuario.findById(dto.getIdUsuario());
        if (usuario.isEmpty()) {
            return "No se encontro el usuario";
        }

        Optional<Hospedaje> hospedaje = repoHospedaje.findById(dto.getIdHospedaje());
        if (hospedaje.isEmpty()) {
            return "No se encontro el hospedaje";
        }

        // fechas
        if (dto.getFechaCheckIn() == null || dto.getFechaCheckOut() == null)
            return "fechas requeridas";

        if (!dto.getFechaCheckOut().isAfter(dto.getFechaCheckIn()))
            return "rango de fechas invalido";

        // cantidades
        if (dto.getCantAdultos() < 1)
            return "debe haber al menos 1 adulto";
        if (dto.getCantNinos() < 0)
            return "cantidad de ninos invalida";
        if (dto.getCantBebes() < 0)
            return "cantidad de bebes invalida";
        if (dto.getCantMascotas() < 0)
            return "cantidad de mascotas invalida";

        if((dto.getCantAdultos()+ dto.getCantBebes()+ dto.getCantNinos())>hospedaje.get().getCapacidad_maxima())
            return "La cantidad de personas supera la cantidad maxima";
        
        if(dto.getCantMascotas()>0 && hospedaje.get().getAdmite_mascotas()==false){
            return "Este hospedaje no admite mascotas";
        }

        // precio disponible
        if (hospedaje.get().getPrecioPorNoche() == null || hospedaje.get().getPrecioPorNoche().signum() < 0)
            return "precio del hospedaje invalido";

        // disponibilidad (sin solapes)
        boolean solapa = repoReserva.existeOverlap(
                hospedaje.get().getId(), dto.getFechaCheckIn(), dto.getFechaCheckOut());
        if (solapa)
            return "rango no disponible";

        return null;
    }

    private ReservaDTO toDTO(Reserva reserva) {
        ReservaDTO dto = new ReservaDTO();
        dto.setId(reserva.getId());
        dto.setIdUsuario(reserva.getUsuario().getId());
        dto.setIdHospedaje(reserva.getHospedaje().getId());
        dto.setFechaCheckIn(reserva.getFechaCheckIn());
        dto.setFechaCheckOut(reserva.getFechaCheckOut());
        dto.setCantNinos(reserva.getCantNinos());
        dto.setCantAdultos(reserva.getCantAdultos());
        dto.setCantBebes(reserva.getCantBebes());
        dto.setCantMascotas(reserva.getCantMascotas());
        dto.setImporte_total(reserva.getImporte_total());
        return dto;
    }

}
