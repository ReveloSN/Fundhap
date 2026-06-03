package com.fundasoftai.controller;

import com.fundasoftai.dto.TestRequest;
import com.fundasoftai.service.TestService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/tests")
public class TestController {

    private final TestService testService;

    public TestController(TestService testService) {
        this.testService = testService;
    }

    @PostMapping
    public ResponseEntity<?> crearTest(@Valid @RequestBody TestRequest request) {
        try {
            return ResponseEntity.ok(testService.crearTest(request));
        } catch (IllegalArgumentException exception) {
            return errorResponse(exception);
        }
    }

    @GetMapping
    public ResponseEntity<?> listarTest() {
        return ResponseEntity.ok(testService.listarTest());
    }

    @GetMapping("/activos")
    public ResponseEntity<?> listarTestActivos() {
        return ResponseEntity.ok(testService.listarTestActivos());
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> editarTest(@PathVariable String id, @Valid @RequestBody TestRequest request) {
        try {
            return ResponseEntity.ok(testService.editarTest(id, request));
        } catch (IllegalArgumentException exception) {
            return errorResponse(exception);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> desactivarTest(@PathVariable String id) {
        try {
            testService.desactivarTest(id);
            return ResponseEntity.noContent().build();
        } catch (IllegalArgumentException exception) {
            return errorResponse(exception);
        }
    }

    private ResponseEntity<String> errorResponse(IllegalArgumentException exception) {
        HttpStatus status = exception.getMessage().contains("no encontrado") ? HttpStatus.NOT_FOUND : HttpStatus.BAD_REQUEST;
        return ResponseEntity.status(status).body(exception.getMessage());
    }
}
