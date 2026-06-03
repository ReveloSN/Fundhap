package com.fundasoftai.service;

import com.fundasoftai.dto.RegistrarRespuestasRequest;
import com.fundasoftai.dto.RespuestaRequest;
import com.fundasoftai.model.Evaluacion;
import com.fundasoftai.repository.EvaluacionRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class EvaluacionServiceImplTest {

    @Mock
    private EvaluacionRepository evaluacionRepository;

    @InjectMocks
    private EvaluacionServiceImpl evaluacionService;

    @Test
    void calcularResultadoRechazaEvaluacionSinRespuestas() {
        Evaluacion evaluacion = new Evaluacion();
        evaluacion.setId("eva-1");
        evaluacion.setEstado("PENDIENTE");

        when(evaluacionRepository.findById("eva-1")).thenReturn(Optional.of(evaluacion));

        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> evaluacionService.calcularResultado("eva-1"));
        assertEquals("No se puede calcular evaluacion sin respuestas", exception.getMessage());
    }

    @Test
    void calcularResultadoClasificaNivelMedio() {
        Evaluacion evaluacion = new Evaluacion();
        evaluacion.setId("eva-1");
        evaluacion.setEstado("RESPONDIDA");
        RespuestaRequest respuestaUno = new RespuestaRequest();
        respuestaUno.setPreguntaId("p1");
        respuestaUno.setOpcionSeleccionada("o1");
        respuestaUno.setPuntaje(2);
        RespuestaRequest respuestaDos = new RespuestaRequest();
        respuestaDos.setPreguntaId("p2");
        respuestaDos.setOpcionSeleccionada("o2");
        respuestaDos.setPuntaje(1);

        RegistrarRespuestasRequest respuestasRequest = new RegistrarRespuestasRequest();
        respuestasRequest.setRespuestas(List.of(respuestaUno, respuestaDos));

        when(evaluacionRepository.findById("eva-1")).thenReturn(Optional.of(evaluacion));
        when(evaluacionRepository.save(any())).thenAnswer(invocation -> invocation.getArgument(0));

        evaluacionService.registrarRespuestas("eva-1", respuestasRequest);
        var response = evaluacionService.calcularResultado("eva-1");

        assertEquals(3, response.getPuntajeTotal());
        assertEquals("MEDIO", response.getNivelResultado());
        assertEquals("RESULTADO_CALCULADO", response.getEstado());
    }
}
