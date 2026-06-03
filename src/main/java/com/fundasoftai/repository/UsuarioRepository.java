package com.fundasoftai.repository;

import com.fundasoftai.model.Usuario;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;
import java.util.Optional;

public interface UsuarioRepository extends MongoRepository<Usuario, String> {

    Optional<Usuario> findByCorreo(String correo);

    List<Usuario> findByRol(String rol);

    boolean existsByCorreo(String correo);
}
