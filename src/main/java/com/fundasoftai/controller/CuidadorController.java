package com.fundasoftai.controller;

import com.fundasoftai.dto.CuidadorRequest;
import com.fundasoftai.service.CuidadorService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/cuidadores")
public class CuidadorController {

    private final CuidadorService cuidadorService;

    public CuidadorController(CuidadorService cuidadorService) {
        this.cuidadorService = cuidadorService;
    }

    @PostMapping
    public ResponseEntity<?> registrarCuidador(@Valid @RequestBody CuidadorRequest request) {
        try {
            return ResponseEntity.ok(cuidadorService.registrarCuidador(request));
        } catch (IllegalArgumentException exception) {
            return errorResponse(exception);
        }
    }

    @PostMapping("/asociar")
    public ResponseEntity<?> asociarCuidadorPaciente(@RequestParam String pacienteId, @RequestParam String cuidadorId) {
        try {
            cuidadorService.asociarCuidadorPaciente(pacienteId, cuidadorId);
            return ResponseEntity.ok("Cuidador asociado al paciente");
        } catch (IllegalArgumentException exception) {
            return errorResponse(exception);
        }
    }

    private ResponseEntity<String> errorResponse(IllegalArgumentException exception) {
        HttpStatus status = exception.getMessage().contains("no encontrado") ? HttpStatus.NOT_FOUND : HttpStatus.BAD_REQUEST;
        return ResponseEntity.status(status).body(exception.getMessage());
    }
}
