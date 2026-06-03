package com.fundasoftai.repository;

import com.fundasoftai.model.Cuidador;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface CuidadorRepository extends MongoRepository<Cuidador, String> {

    Optional<Cuidador> findByCorreo(String correo);

    boolean existsByCorreo(String correo);
}
