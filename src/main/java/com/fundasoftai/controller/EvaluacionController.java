package com.fundasoftai.controller;

import com.fundasoftai.dto.EvaluacionRequest;
import com.fundasoftai.dto.RegistrarRespuestasRequest;
import com.fundasoftai.service.EvaluacionService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/evaluaciones")
public class EvaluacionController {

    private final EvaluacionService evaluacionService;

    public EvaluacionController(EvaluacionService evaluacionService) {
        this.evaluacionService = evaluacionService;
    }

    @PostMapping
    public ResponseEntity<?> asignarTest(@Valid @RequestBody EvaluacionRequest request) {
        try {
            return ResponseEntity.ok(evaluacionService.asignarTest(request));
        } catch (IllegalArgumentException exception) {
            return errorResponse(exception);
        }
    }

    @PostMapping("/{id}/respuestas")
    public ResponseEntity<?> registrarRespuestas(@PathVariable String id, @Valid @RequestBody RegistrarRespuestasRequest request) {
        try {
            return ResponseEntity.ok(evaluacionService.registrarRespuestas(id, request));
        } catch (IllegalArgumentException exception) {
            return errorResponse(exception);
        }
    }

    @PostMapping("/{id}/calcular")
    public ResponseEntity<?> calcularResultado(@PathVariable String id) {
        try {
            return ResponseEntity.ok(evaluacionService.calcularResultado(id));
        } catch (IllegalArgumentException exception) {
            return errorResponse(exception);
        }
    }

    @PostMapping("/{id}/finalizar")
    public ResponseEntity<?> finalizarEvaluacion(@PathVariable String id) {
        try {
            return ResponseEntity.ok(evaluacionService.finalizarEvaluacion(id));
        } catch (IllegalArgumentException exception) {
            return errorResponse(exception);
        }
    }

    @GetMapping("/paciente/{pacienteId}/historial")
    public ResponseEntity<?> consultarHistorialPaciente(@PathVariable String pacienteId) {
        try {
            return ResponseEntity.ok(evaluacionService.consultarHistorialPaciente(pacienteId));
        } catch (IllegalArgumentException exception) {
            return errorResponse(exception);
        }
    }

    private ResponseEntity<String> errorResponse(IllegalArgumentException exception) {
        HttpStatus status = exception.getMessage().contains("no encontrado") ? HttpStatus.NOT_FOUND : HttpStatus.BAD_REQUEST;
        return ResponseEntity.status(status).body(exception.getMessage());
    }
}
