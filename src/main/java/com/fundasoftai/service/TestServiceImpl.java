package com.fundasoftai.service;

import com.fundasoftai.dto.OpcionRequest;
import com.fundasoftai.dto.PreguntaRequest;
import com.fundasoftai.dto.TestRequest;
import com.fundasoftai.dto.TestResponse;
import com.fundasoftai.model.Opcion;
import com.fundasoftai.model.Pregunta;
import com.fundasoftai.repository.TestRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class TestServiceImpl implements TestService {

    private final TestRepository testRepository;

    public TestServiceImpl(TestRepository testRepository) {
        this.testRepository = testRepository;
    }

    @Override
    public TestResponse crearTest(TestRequest request) {
        validarTest(request);
        com.fundasoftai.model.Test test = construirTest(request);
        test.setActivo(true);
        return toResponse(testRepository.save(test));
    }

    @Override
    public List<TestResponse> listarTest() {
        return testRepository.findAll().stream().map(this::toResponse).toList();
    }

    @Override
    public List<TestResponse> listarTestActivos() {
        return testRepository.findByActivo(true).stream().map(this::toResponse).toList();
    }

    @Override
    public com.fundasoftai.model.Test buscarEntidadPorId(String id) {
        return testRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Test no encontrado"));
    }

    @Override
    public TestResponse editarTest(String id, TestRequest request) {
        validarTest(request);
        com.fundasoftai.model.Test test = buscarEntidadPorId(id);
        test.setNombre(request.getNombre());
        test.setArea(request.getArea());
        test.setEdadMinima(request.getEdadMinima());
        test.setEdadMaxima(request.getEdadMaxima());
        test.setPreguntas(mapPreguntas(request.getPreguntas()));
        test.editarTest();
        return toResponse(testRepository.save(test));
    }

    @Override
    public void desactivarTest(String id) {
        com.fundasoftai.model.Test test = buscarEntidadPorId(id);
        test.setActivo(false);
        testRepository.save(test);
    }

    private void validarTest(TestRequest request) {
        if (request.getNombre() == null || request.getNombre().isBlank()) {
            throw new IllegalArgumentException("Un test debe tener nombre");
        }
        if (request.getArea() == null || request.getArea().isBlank()) {
            throw new IllegalArgumentException("Un test debe tener area");
        }
        if (request.getEdadMinima() == null || request.getEdadMaxima() == null) {
            throw new IllegalArgumentException("Un test debe tener edad minima y edad maxima");
        }
        if (request.getPreguntas() == null || request.getPreguntas().isEmpty()) {
            throw new IllegalArgumentException("Un test debe tener al menos una pregunta");
        }
        for (PreguntaRequest pregunta : request.getPreguntas()) {
            if (pregunta.getOpciones() == null || pregunta.getOpciones().isEmpty()) {
                throw new IllegalArgumentException("Una pregunta debe tener al menos una opcion");
            }
            for (OpcionRequest opcion : pregunta.getOpciones()) {
                if (opcion.getPuntaje() == null) {
                    throw new IllegalArgumentException("Cada opcion debe tener puntaje");
                }
            }
        }
    }

    private com.fundasoftai.model.Test construirTest(TestRequest request) {
        return new com.fundasoftai.model.Test(null, request.getNombre(), request.getArea(), request.getEdadMinima(),
                request.getEdadMaxima(), true, mapPreguntas(request.getPreguntas()));
    }

    private List<Pregunta> mapPreguntas(List<PreguntaRequest> preguntas) {
        return preguntas.stream()
                .map(pregunta -> new Pregunta(UUID.randomUUID().toString(), pregunta.getTexto(), pregunta.getTipo(), mapOpciones(pregunta.getOpciones())))
                .toList();
    }

    private List<Opcion> mapOpciones(List<OpcionRequest> opciones) {
        return opciones.stream()
                .map(opcion -> new Opcion(UUID.randomUUID().toString(), opcion.getTexto(), opcion.getPuntaje()))
                .toList();
    }

    private TestResponse toResponse(com.fundasoftai.model.Test test) {
        int cantidadPreguntas = test.getPreguntas() == null ? 0 : test.getPreguntas().size();
        return new TestResponse(test.getId(), test.getNombre(), test.getArea(), test.getEdadMinima(),
                test.getEdadMaxima(), test.getActivo(), cantidadPreguntas);
    }
}
