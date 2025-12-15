package com.example.reservaciones.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.reservaciones.entity.Usuario;

public interface UsuarioRepository extends JpaRepository<Usuario, Integer>{
    
    @Query("select u from Usuario u where lower(u.email)= lower(trim(:email))")
    Optional<Usuario> findByEmailIgnoreCase(@Param("email") String email);
}
