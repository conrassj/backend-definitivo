package com.example.reservaciones.DTO;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import com.example.reservaciones.entity.Reserva;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class HospedajeDTO {

    private Integer id;

    @NotBlank
    @Size(max = 100)
    private String nombre;

    @Size(max = 500)
    private String descripcion;

    private Integer capacidad_maxima;

    @Size(max=200)
    private String direccion;

    @Size(max = 500)
    private String imagen;

    @PositiveOrZero
    private BigDecimal precioPorNoche;

    private LocalDateTime fechaCreacion;

    private LocalDateTime fechaModificacion;

    @Size(max = 50)
    private String tipoHospedaje;

    private Boolean admite_mascotas;

    @Size(max = 100)
    private String ciudad;

    @Size(max = 100)
    private String pais;

    private List<Reserva> reservas;

    private Integer id_usuario;
}
