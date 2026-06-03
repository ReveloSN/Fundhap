package com.fundasoftai.repository;

import com.fundasoftai.model.Evaluacion;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface EvaluacionRepository extends MongoRepository<Evaluacion, String> {

    List<Evaluacion> findByPacienteId(String pacienteId);

    List<Evaluacion> findByProfesionalId(String profesionalId);

    List<Evaluacion> findByEstado(String estado);
}
