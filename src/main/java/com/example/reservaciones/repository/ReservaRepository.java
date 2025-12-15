package com.example.reservaciones.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.reservaciones.entity.Reserva;

public interface ReservaRepository extends JpaRepository<Reserva, Integer>{
    List<Reserva> findByHospedajeId(Integer id);

       @Query("""
       select count(r) > 0
       from Reserva r
       where r.hospedaje.id = :idHospedaje
         and :nuevoCheckIn < r.fechaCheckOut
         and :nuevoCheckOut > r.fechaCheckIn
    """)
    Boolean existeOverlap(
        @Param("idHospedaje") Integer idHospedaje,
        @Param("nuevoCheckIn") LocalDate nuevoCheckIn,
        @Param("nuevoCheckOut") LocalDate nuevoCheckOut
    );
    // por usuario (ID del usuario dueño de la reserva)
    List<Reserva> findByUsuario_Id(Integer idUsuario);

    // por hospedaje (todas las reservas de un hospedaje)
    List<Reserva> findByHospedaje_Id(Integer idHospedaje);

    // combinados (ej: reservas de un usuario en un hospedaje)
    List<Reserva> findByUsuario_IdAndHospedaje_Id(Integer idUsuario, Integer idHospedaje);
}
