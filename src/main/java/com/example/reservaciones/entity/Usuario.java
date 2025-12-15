package com.example.reservaciones.entity;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.fasterxml.jackson.annotation.JsonFormat;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@NoArgsConstructor
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@ToString(exclude = "reservas")
@Entity
@Table(name = "usuario")
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_usuario")
    private Integer id;

    @NotBlank
    @Size(max = 100)
    @Column(name = "username", nullable = false, length = 100, unique = true)
    private String username;

    @NotBlank
    @Size(max = 50)
    @Column(name = "password", nullable = false, length = 50)
    private String password;

    @NotBlank
    @Email
    @Size(max = 100)
    @Column(name = "email", nullable = false, length = 100, unique = true, updatable = false)
    private String email;

    @NotBlank
    @Size(max = 50)
    @Column(name = "nombre", nullable = false, length = 50)
    private String nombre;

    @NotBlank
    @Size(max = 50)
    @Column(name = "apellido", nullable = false, length = 50)
    private String apellido;

    @NotBlank
    @Column(name = "telefono", nullable = false, length = 30)
    private String telefono;

    // ⚠️ AHORA OPCIONAL
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Column(name = "fecha_nacimiento", nullable = true)
    private LocalDate fecha_nacimiento;

    @NotNull
    @Size(max = 100)
    @Column(name = "pais", nullable = false)
    private String pais;

    @NotNull
    @Size(max = 100)
    @Column(name = "provincia", nullable = false)
    private String provincia;

    @NotNull
    @Size(max = 100)
    @Column(name = "localidad", nullable = false)
    private String localidad;

    @CreationTimestamp
    @Column(name = "fecha_creacion", updatable = false)
    private LocalDateTime fechaCreacion;

    @UpdateTimestamp
    @Column(name = "fecha_modificacion")
    private LocalDateTime fechaModificacion;

    @NotBlank
    @Size(max = 50)
    @Column(name = "tipo_usuario", nullable = false, length = 50)
    private String tipo_usuario;

    @OneToMany(mappedBy = "usuario")
    @JsonManagedReference("usuario-reservas")
    private List<Reserva> reservas = new ArrayList<>();

    @OneToMany(mappedBy = "usuario")
    @JsonManagedReference("usuario-hospedajes")
    private List<Hospedaje> hospedajes = new ArrayList<>();
}
