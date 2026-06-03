package com.fundasoftai.service;

import com.fundasoftai.dto.EvaluacionRequest;
import com.fundasoftai.dto.RegistrarRespuestasRequest;
import com.fundasoftai.dto.EvaluacionResponse;
import com.fundasoftai.model.Evaluacion;

import java.util.List;

public interface EvaluacionService {

    EvaluacionResponse asignarTest(EvaluacionRequest request);

    EvaluacionResponse registrarRespuestas(String evaluacionId, RegistrarRespuestasRequest request);

    EvaluacionResponse calcularResultado(String evaluacionId);

    List<EvaluacionResponse> consultarHistorialPaciente(String pacienteId);

    Evaluacion buscarEntidadPorId(String id);

    EvaluacionResponse finalizarEvaluacion(String id);
}
