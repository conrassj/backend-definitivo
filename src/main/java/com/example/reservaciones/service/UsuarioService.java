package com.example.reservaciones.service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.reservaciones.DTO.UsuarioDTO;
import com.example.reservaciones.entity.Reserva;
import com.example.reservaciones.entity.Usuario;
import com.example.reservaciones.repository.UsuarioRepository;

import jakarta.persistence.EntityNotFoundException;

@Service
public class UsuarioService {
    private final UsuarioRepository repo;

    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.repo = usuarioRepository;
    }


    public UsuarioDTO login(String email, String password){
    String e = email == null ? null : email.trim();
    Optional<Usuario> usuario = repo.findByEmailIgnoreCase(e);
    if (usuario.isEmpty()) {
        throw new EntityNotFoundException("No se encontro un usuario con este email");
    }
    if (usuario.get().getPassword().equals(password)) {
        return toDTO(usuario.get());
    } else {
        throw new EntityNotFoundException("Contraseña equivocada");
    }
}

    // Busca un usario en especifico y lo devuelve en un Data Transfer Object
    public UsuarioDTO getUserById(Integer id) {
        // this::toDTO funciona igual que hacer un u->this.toDTO(u)
        // .map en Optional se ejecuta solo si el retorno esta presente
        // si no encuentra nada devuelve null (.orElse(null))
        return repo.findById(id).map(this::toDTO).orElse(null);
    }

    public UsuarioDTO getUserByEmail(String email) {
        return repo.findByEmailIgnoreCase(email).map(this::toDTO).orElse(null);
    }

    // Recibe todos los usuarios y los pasa a un Data Transfer Object y los mete a
    // una lista
    public List<UsuarioDTO> getUsuarios() {
        List<Usuario> usuarios = repo.findAll();
        List<UsuarioDTO> usuariosDTO = new ArrayList<>();
        for (Usuario u : usuarios)
            usuariosDTO.add(toDTO(u));
        return usuariosDTO;
    }

    // Recibe un Data Transfer Object y lo asigna a la entidad original
    // correspondiente con los campos nuevos
    public String saveUsuario(UsuarioDTO dto) {
        if (dto.getId() == null)
            return "Falta id de usuario";
        return repo.findById(dto.getId()).map(usuario -> {
            // No modificar email (columna updatable=false)
            // No modificar tipoUsuario (regla de negocio)
            usuario.setUsername(dto.getUsername());
            usuario.setPassword(dto.getPassword());
            usuario.setNombre(dto.getNombre());
            usuario.setApellido(dto.getApellido());
            usuario.setTelefono(dto.getTelefono());
            usuario.setFecha_nacimiento(dto.getFecha_nacimiento());
            usuario.setPais(dto.getPais());
            usuario.setProvincia(dto.getProvincia());
            usuario.setLocalidad(dto.getLocalidad());
            usuario.setFechaModificacion(LocalDateTime.now());
            repo.save(usuario);
            return "El usuario se actualizo";
        }).orElse("No se encontro el usuario");
    }

    // Comprueba si el email ya esta registrado, si es asi devuelve un String con el
    // aviso, si no esta regsitrado convierte el DTO en DAO, rellena la informacion
    // faltante y lo guarda
    public String registerCliente(UsuarioDTO dto) {

        if (validarUsuario(dto) != null) {
            return validarUsuario(dto);
        }

        Usuario usuario = new Usuario();
        usuario.setUsername(dto.getUsername());
        usuario.setPassword(dto.getPassword());
        usuario.setEmail(dto.getEmail());
        usuario.setNombre(dto.getNombre());
        usuario.setApellido(dto.getApellido());
        usuario.setTelefono(dto.getTelefono());
        usuario.setFecha_nacimiento(dto.getFecha_nacimiento());
        usuario.setPais(dto.getPais());
        usuario.setProvincia(dto.getProvincia());
        usuario.setLocalidad(dto.getLocalidad());
        usuario.setFechaCreacion(LocalDateTime.now());
        usuario.setTipo_usuario(dto.getTipo_usuario());
        repo.save(usuario);
        return "El usuario fue creado exitosamente";
    }

    // Devuelve todas las reservas del usuario, si no encuentra el usuario tira
    // error con el mensaje
    public List<Reserva> getReservasUser(Integer id) {
        UsuarioDTO usuario = getUserById(id);
        if (usuario == null) {
            throw new EntityNotFoundException("Usuario no encontrado");
        }
        return usuario.getReservas();
    }

    // No devuelve el tipo de usuario, si se quiere mostrar el tipo de usuario hay
    // que agregarlo
    private UsuarioDTO toDTO(Usuario usuario) {
        UsuarioDTO dto = new UsuarioDTO();
        dto.setId(usuario.getId());
        dto.setUsername(usuario.getUsername());
        dto.setPassword(usuario.getPassword());
        dto.setEmail(usuario.getEmail());
        dto.setNombre(usuario.getNombre());
        dto.setApellido(usuario.getApellido());
        dto.setTelefono(usuario.getTelefono());
        dto.setFecha_nacimiento(usuario.getFecha_nacimiento());
        dto.setPais(usuario.getPais());
        dto.setProvincia(usuario.getProvincia());
        dto.setLocalidad(usuario.getLocalidad());
        dto.setReservas(usuario.getReservas());
        dto.setHospedajes(usuario.getHospedajes());
        dto.setTipo_usuario(usuario.getTipo_usuario());
        return dto;
    }

    private String validarUsuario(UsuarioDTO usuario) {

        // username
        if (usuario.getUsername() == null || usuario.getUsername().isBlank())
            return "username requerido";
        if (usuario.getUsername().length() > 100)
            return "username excede 100 chars";

        // password
        if (usuario.getPassword() == null || usuario.getPassword().isBlank())
            return "password requerido";
        if (usuario.getPassword().length() > 50)
            return "password excede 50 chars";

        // email
        if (usuario.getEmail() == null || usuario.getEmail().isBlank())
            return "email requerido";
        if (repo.findByEmailIgnoreCase(usuario.getEmail()).isPresent())
            return "email ya registrado";

        // nombre y apellido
        if (usuario.getNombre() == null || usuario.getNombre().isBlank())
            return "nombre requerido";
        if (usuario.getNombre().length() > 50)
            return "nombre excede 50 chars";

        if (usuario.getApellido() == null || usuario.getApellido().isBlank())
            return "apellido requerido";
        if (usuario.getApellido().length() > 50)
            return "apellido excede 50 chars";

        // telefono
        if (usuario.getTelefono() == null || usuario.getTelefono().isBlank())
            return "telefono requerido";
        if (usuario.getTelefono().length() > 30)
            return "telefono excede 30 chars";

        // fecha_nacimiento
        if (usuario.getFecha_nacimiento() == null)
            return "fecha_nacimiento requerida";
        if (usuario.getFecha_nacimiento().isAfter(java.time.LocalDate.now()))
            return "fecha_nacimiento futura";

        // ubicacion
        if (usuario.getPais() == null || usuario.getPais().isBlank())
            return "pais requerido";
        if (usuario.getPais().length() > 100)
            return "pais excede 100 chars";

        if (usuario.getProvincia() == null || usuario.getProvincia().isBlank())
            return "provincia requerida";
        if (usuario.getProvincia().length() > 100)
            return "provincia excede 100 chars";

        if (usuario.getLocalidad() == null || usuario.getLocalidad().isBlank())
            return "localidad requerida";
        if (usuario.getLocalidad().length() > 100)
            return "localidad excede 100 chars";
        return null;
    }
}
