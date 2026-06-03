package com.fundasoftai.controller;

import com.fundasoftai.dto.CorreoRequest;
import com.fundasoftai.dto.InformeRequest;
import com.fundasoftai.service.InformeService;
import jakarta.validation.Valid;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/informes")
public class InformeController {

    private final InformeService informeService;

    public InformeController(InformeService informeService) {
        this.informeService = informeService;
    }

    @PostMapping("/evaluacion/{evaluacionId}/generar-ia")
    public ResponseEntity<?> generarInformeIA(@PathVariable String evaluacionId) {
        try {
            return ResponseEntity.ok(informeService.generarInformeIA(evaluacionId));
        } catch (IllegalArgumentException exception) {
            return errorResponse(exception);
        }
    }

    @PostMapping("/evaluacion/{evaluacionId}/manual")
    public ResponseEntity<?> generarInformeManual(@PathVariable String evaluacionId, @RequestBody InformeRequest request) {
        try {
            return ResponseEntity.ok(informeService.generarInformeManual(evaluacionId, request));
        } catch (IllegalArgumentException exception) {
            return errorResponse(exception);
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> editarInforme(@PathVariable String id, @RequestBody InformeRequest request) {
        try {
            return ResponseEntity.ok(informeService.editarInforme(id, request));
        } catch (IllegalArgumentException exception) {
            return errorResponse(exception);
        }
    }

    @PostMapping("/{id}/aprobar")
    public ResponseEntity<?> aprobarInforme(@PathVariable String id, @RequestParam String profesionalId) {
        try {
            return ResponseEntity.ok(informeService.aprobarInforme(id, profesionalId));
        } catch (IllegalArgumentException exception) {
            return errorResponse(exception);
        }
    }

    @PostMapping("/{id}/enviar-correo")
    public ResponseEntity<?> enviarInformeCorreo(@PathVariable String id, @Valid @RequestBody CorreoRequest request) {
        try {
            informeService.enviarInformeCorreo(id, request);
            return ResponseEntity.ok("Correo simulado enviado y registrado");
        } catch (IllegalArgumentException exception) {
            return errorResponse(exception);
        }
    }

    @GetMapping("/{id}/pdf")
    public ResponseEntity<?> descargarPDF(@PathVariable String id) {
        try {
            byte[] pdf = informeService.descargarPDF(id);
            return ResponseEntity.ok()
                    .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=informe-" + id + ".pdf")
                    .contentType(MediaType.APPLICATION_PDF)
                    .body(pdf);
        } catch (IllegalArgumentException exception) {
            return errorResponse(exception);
        }
    }

    private ResponseEntity<String> errorResponse(IllegalArgumentException exception) {
        HttpStatus status = exception.getMessage().contains("no encontrado") ? HttpStatus.NOT_FOUND : HttpStatus.BAD_REQUEST;
        return ResponseEntity.status(status).body(exception.getMessage());
    }
}
