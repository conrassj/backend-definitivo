package com.example.reservaciones.DTO;

import java.time.LocalDate;
import java.util.List;

import com.example.reservaciones.entity.Hospedaje;
import com.example.reservaciones.entity.Reserva;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class UsuarioDTO {

    private Integer id;

    @NotBlank
    private String username;

    @NotBlank
    private String password;

    @Email
    @NotBlank
    private String email;

    @NotBlank
    private String nombre;

    @NotBlank
    private String apellido;

    @NotBlank
    private String telefono;

    // ⚠️ Opcional
    private LocalDate fecha_nacimiento;

    @NotBlank
    private String pais;

    @NotBlank
    private String provincia;

    @NotBlank
    private String localidad;

    private List<Reserva> reservas;

    private List<Hospedaje> hospedajes;

    @NotBlank
    private String tipo_usuario;
}
