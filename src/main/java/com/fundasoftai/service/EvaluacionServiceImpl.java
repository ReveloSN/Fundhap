package com.fundasoftai.service;

import com.fundasoftai.dto.EvaluacionRequest;
import com.fundasoftai.dto.EvaluacionResponse;
import com.fundasoftai.dto.RegistrarRespuestasRequest;
import com.fundasoftai.dto.RespuestaRequest;
import com.fundasoftai.model.Evaluacion;
import com.fundasoftai.model.Respuesta;
import com.fundasoftai.model.Test;
import com.fundasoftai.repository.EvaluacionRepository;
import com.fundasoftai.repository.PacienteRepository;
import com.fundasoftai.repository.TestRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
public class EvaluacionServiceImpl implements EvaluacionService {

    private static final String ESTADO_PENDIENTE = "PENDIENTE";
    private static final String ESTADO_RESPONDIDA = "RESPONDIDA";
    private static final String ESTADO_RESULTADO_CALCULADO = "RESULTADO_CALCULADO";
    private static final String NIVEL_BAJO = "BAJO";
    private static final String NIVEL_MEDIO = "MEDIO";
    private static final String NIVEL_ALTO = "ALTO";

    private final EvaluacionRepository evaluacionRepository;
    private final PacienteRepository pacienteRepository;
    private final TestRepository testRepository;

    public EvaluacionServiceImpl(EvaluacionRepository evaluacionRepository, PacienteRepository pacienteRepository,
                                 TestRepository testRepository) {
        this.evaluacionRepository = evaluacionRepository;
        this.pacienteRepository = pacienteRepository;
        this.testRepository = testRepository;
    }

    @Override
    public EvaluacionResponse asignarTest(EvaluacionRequest request) {
        if (!pacienteRepository.existsById(request.getPacienteId())) {
            throw new IllegalArgumentException("Paciente no encontrado");
        }
        if (!testRepository.existsById(request.getTestId())) {
            throw new IllegalArgumentException("Test no encontrado");
        }
        Evaluacion evaluacion = new Evaluacion(null, request.getPacienteId(), request.getProfesionalId(), request.getTestId(),
                ESTADO_PENDIENTE, LocalDateTime.now(), null, null, null, request.getObservacionesIniciales());
        return toResponse(evaluacionRepository.save(evaluacion));
    }

    @Override
    public EvaluacionResponse registrarRespuestas(String evaluacionId, RegistrarRespuestasRequest request) {
        Evaluacion evaluacion = buscarEntidadPorId(evaluacionId);
        if (request.getRespuestas() == null || request.getRespuestas().isEmpty()) {
            throw new IllegalArgumentException("Debe registrar al menos una respuesta");
        }
        evaluacion.setRespuestas(mapRespuestas(request.getRespuestas()));
        evaluacion.setEstado(ESTADO_RESPONDIDA);
        return toResponse(evaluacionRepository.save(evaluacion));
    }

    @Override
    public EvaluacionResponse calcularResultado(String evaluacionId) {
        Evaluacion evaluacion = buscarEntidadPorId(evaluacionId);
        if (evaluacion.getRespuestas() == null || evaluacion.getRespuestas().isEmpty()) {
            throw new IllegalArgumentException("No se puede calcular evaluacion sin respuestas");
        }
        evaluacion.calcularResultado();
        int puntajeMaximo = calcularPuntajeMaximo(evaluacion);
        evaluacion.setNivelResultado(clasificarResultado(evaluacion.getPuntajeTotal(), puntajeMaximo));
        evaluacion.setEstado(ESTADO_RESULTADO_CALCULADO);
        return toResponse(evaluacionRepository.save(evaluacion));
    }

    @Override
    public List<EvaluacionResponse> consultarHistorialPaciente(String pacienteId) {
        if (pacienteRepository != null && !pacienteRepository.existsById(pacienteId)) {
            throw new IllegalArgumentException("Paciente no encontrado");
        }
        return evaluacionRepository.findByPacienteId(pacienteId).stream().map(this::toResponse).toList();
    }

    @Override
    public Evaluacion buscarEntidadPorId(String id) {
        return evaluacionRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Evaluacion no encontrada"));
    }

    @Override
    public EvaluacionResponse finalizarEvaluacion(String id) {
        Evaluacion evaluacion = buscarEntidadPorId(id);
        evaluacion.finalizarEvaluacion();
        return toResponse(evaluacionRepository.save(evaluacion));
    }

    private List<Respuesta> mapRespuestas(List<RespuestaRequest> respuestas) {
        return respuestas.stream()
                .map(respuesta -> new Respuesta(UUID.randomUUID().toString(), respuesta.getPreguntaId(),
                        respuesta.getOpcionSeleccionada(), respuesta.getPuntaje()))
                .toList();
    }

    private int calcularPuntajeMaximo(Evaluacion evaluacion) {
        if (testRepository != null && evaluacion.getTestId() != null && !evaluacion.getTestId().isBlank()) {
            return testRepository.findById(evaluacion.getTestId())
                    .map(Test::calcularPuntajeMaximo)
                    .filter(maximo -> maximo > 0)
                    .orElseGet(() -> calcularPuntajeMaximoPorDefecto(evaluacion));
        }
        return calcularPuntajeMaximoPorDefecto(evaluacion);
    }

    private int calcularPuntajeMaximoPorDefecto(Evaluacion evaluacion) {
        return evaluacion.getRespuestas().size() * 3;
    }

    private String clasificarResultado(Integer puntajeTotal, int puntajeMaximo) {
        if (puntajeMaximo <= 0) {
            return NIVEL_BAJO;
        }
        double porcentaje = (puntajeTotal == null ? 0 : puntajeTotal) * 100.0 / puntajeMaximo;
        if (porcentaje <= 40.0) {
            return NIVEL_BAJO;
        }
        if (porcentaje <= 70.0) {
            return NIVEL_MEDIO;
        }
        return NIVEL_ALTO;
    }

    private EvaluacionResponse toResponse(Evaluacion evaluacion) {
        return new EvaluacionResponse(evaluacion.getId(), evaluacion.getPacienteId(), evaluacion.getProfesionalId(),
                evaluacion.getTestId(), evaluacion.getEstado(), evaluacion.getPuntajeTotal(), evaluacion.getNivelResultado());
    }
}
