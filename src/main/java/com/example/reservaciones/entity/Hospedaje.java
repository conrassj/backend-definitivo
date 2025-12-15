package com.example.reservaciones.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.ForeignKey;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@NoArgsConstructor
@ToString(exclude = "reservas")
@Entity
@Table(name = "hospedaje")
public class Hospedaje {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_hospedaje")
    private Integer id;

    @NotBlank @Size(max = 100)
    @Column(name = "nombre", nullable = false, length = 100)
    private String nombre;

    @Size(max = 500)
    @Column(name = "descripcion", length = 500)
    private String descripcion;

    @Column(name="capacidad_maxima")
    private Integer capacidad_maxima;

    @NotBlank @Size(max=200)
    @Column(name="direccion", length=200)
    private String direccion;

    @Size(max = 500)
    @Column(name = "imagen", length = 500)
    private String imagen;

    @PositiveOrZero
    @Column(name = "precio_por_noche")
    private BigDecimal precioPorNoche;

    @CreationTimestamp
    @Column(name = "fecha_creacion", updatable = false)
    private LocalDateTime fechaCreacion;

    @UpdateTimestamp
    @Column(name = "fecha_modificacion")
    private LocalDateTime fechaModificacion;

    @Size(max = 50)
    @Column(name = "tipo_hospedaje", length = 50)
    private String tipoHospedaje;

    @Column(name="admite_mascotas")
    private Boolean admite_mascotas;

    @Size(max = 100)
    @Column(name = "ciudad", length = 100)
    private String ciudad;

    @Size(max = 100)
    @Column(name = "pais", length = 100)
    private String pais;

        @ManyToOne(optional = false)
    @JoinColumn(
        name = "id_usuario",
        nullable = false,
        foreignKey = @ForeignKey(name = "id_usuario")
    )
    @JsonBackReference("usuario-hospedajes")
    private Usuario usuario;

    @OneToMany(mappedBy = "hospedaje")
    @JsonManagedReference("hospedaje-reservas")
    private List<Reserva> reservas = new ArrayList<>();
}
