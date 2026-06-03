package com.fundasoftai.repository;

import com.fundasoftai.model.RegistroCorreo;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface RegistroCorreoRepository extends MongoRepository<RegistroCorreo, String> {

    List<RegistroCorreo> findByCorreoDestinatario(String correoDestinatario);

    List<RegistroCorreo> findByInformeId(String informeId);
}
