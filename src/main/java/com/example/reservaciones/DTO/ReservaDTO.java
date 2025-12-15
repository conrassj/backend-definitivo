package com.example.reservaciones.DTO;

import java.math.BigDecimal;
import java.time.LocalDate;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class ReservaDTO {
    private Integer id; // solo se usa en update/delete
    private Integer idUsuario;
    private Integer idHospedaje;
    private LocalDate fechaCheckIn;
    private LocalDate fechaCheckOut;
    private Integer cantNinos;
    private Integer cantAdultos;
    private Integer cantBebes;
    private Integer cantMascotas;
    private BigDecimal importe_total;
}
