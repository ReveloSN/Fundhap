package com.fundasoftai.controller;

import com.fundasoftai.dto.PacienteRequest;
import com.fundasoftai.service.PacienteService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/pacientes")
public class PacienteController {

    private final PacienteService pacienteService;

    public PacienteController(PacienteService pacienteService) {
        this.pacienteService = pacienteService;
    }

    @PostMapping
    public ResponseEntity<?> registrarPaciente(@Valid @RequestBody PacienteRequest request) {
        try {
            return ResponseEntity.ok(pacienteService.registrarPaciente(request));
        } catch (IllegalArgumentException exception) {
            return errorResponse(exception);
        }
    }

    @GetMapping
    public ResponseEntity<?> listarPacientes() {
        return ResponseEntity.ok(pacienteService.listarPacientes());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> buscarPaciente(@PathVariable String id) {
        try {
            return ResponseEntity.ok(pacienteService.buscarPacientePorId(id));
        } catch (IllegalArgumentException exception) {
            return errorResponse(exception);
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> actualizarPaciente(@PathVariable String id, @Valid @RequestBody PacienteRequest request) {
        try {
            return ResponseEntity.ok(pacienteService.actualizarPaciente(id, request));
        } catch (IllegalArgumentException exception) {
            return errorResponse(exception);
        }
    }

    private ResponseEntity<String> errorResponse(IllegalArgumentException exception) {
        HttpStatus status = exception.getMessage().contains("no encontrado") ? HttpStatus.NOT_FOUND : HttpStatus.BAD_REQUEST;
        return ResponseEntity.status(status).body(exception.getMessage());
    }
}
