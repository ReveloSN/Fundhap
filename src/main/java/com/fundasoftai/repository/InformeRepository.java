package com.fundasoftai.repository;

import com.fundasoftai.model.Informe;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;
import java.util.Optional;

public interface InformeRepository extends MongoRepository<Informe, String> {

    Optional<Informe> findByEvaluacionId(String evaluacionId);

    List<Informe> findByEstado(String estado);
}
