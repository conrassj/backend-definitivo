package com.example.reservaciones.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.reservaciones.entity.Hospedaje;

public interface HospedajeRepository extends  JpaRepository<Hospedaje, Integer>{
    public Optional<Hospedaje> findByNombre(String nombre);
  
    public List<Hospedaje> findByUsuario_Id(Integer idUsuario);

    public List<Hospedaje> findAllByUsuario_Id(Integer idUsuario);
}
