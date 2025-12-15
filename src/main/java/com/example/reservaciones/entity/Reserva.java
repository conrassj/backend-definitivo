package com.example.reservaciones.entity;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.ForeignKey;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "reserva")
public class Reserva {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        @Column(name = "id_reserva")
        private Integer id;

        // Relación con FK y MapsId para sincronizar con la PK compuesta
        @ManyToOne(optional = false)
        @JoinColumn(name = "id_usuario", nullable = false, foreignKey = @ForeignKey(name = "id_usuario"))
        @JsonBackReference("usuario-reservas")
        private Usuario usuario;

        @ManyToOne(optional = false)
        @JoinColumn(name = "id_hospedaje", nullable = false, foreignKey = @ForeignKey(name = "id_hospedaje"))
        @JsonBackReference("hospedaje-reservas")
        private Hospedaje hospedaje;

        @NotNull
        @Column(name = "fecha_check_in", nullable = false)
        private LocalDate fechaCheckIn;

        @NotNull
        @Column(name = "fecha_check_out", nullable = false)
        private LocalDate fechaCheckOut;

        @PositiveOrZero
        @Column(name = "cant_ninos", nullable = false)
        private Integer cantNinos = 0;

        @PositiveOrZero
        @Column(name = "cant_adultos", nullable = false)
        private Integer cantAdultos = 1;

        @PositiveOrZero
        @Column(name = "cant_bebes", nullable = false)
        private Integer cantBebes = 0;

        @PositiveOrZero
        @Column(name = "cant_mascotas", nullable = false)
        private Integer cantMascotas = 0;

        @NotNull
        @PositiveOrZero
        @Digits(integer = 9, fraction = 2)
        @Column(name = "importe_total", precision = 11, scale = 2, nullable = false)
        private BigDecimal importe_total;

        @CreationTimestamp
        @Column(name = "fecha_creacion", updatable = false)
        private LocalDateTime fechaCreacion;

        @UpdateTimestamp
        @Column(name = "fecha_modificacion")
        private LocalDateTime fechaModificacion;

}
