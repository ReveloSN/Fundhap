package com.fundasoftai.service;

import com.fundasoftai.dto.CorreoRequest;
import com.fundasoftai.model.Informe;
import com.fundasoftai.model.Profesional;
import com.fundasoftai.repository.EvaluacionRepository;
import com.fundasoftai.repository.InformeRepository;
import com.fundasoftai.repository.RegistroCorreoRepository;
import com.fundasoftai.repository.UsuarioRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class InformeServiceImplTest {

    @Mock
    private InformeRepository informeRepository;
    @Mock
    private EvaluacionRepository evaluacionRepository;
    @Mock
    private UsuarioRepository usuarioRepository;
    @Mock
    private RegistroCorreoRepository registroCorreoRepository;
    @Mock
    private ServicioCorreo servicioCorreo;

    @InjectMocks
    private InformeServiceImpl informeService;

    @Test
    void enviarInformeCorreoRechazaInformeNoAprobado() {
        Informe informe = new Informe();
        informe.setId("inf-1");
        informe.setEstado("BORRADOR");
        when(informeRepository.findById("inf-1")).thenReturn(Optional.of(informe));

        CorreoRequest request = new CorreoRequest();
        request.setCorreoDestinatario("familia@example.com");

        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> informeService.enviarInformeCorreo("inf-1", request));
        assertEquals("No se puede enviar un informe no aprobado", exception.getMessage());
    }

    @Test
    void aprobarInformeSoloPermiteProfesional() {
        Informe informe = new Informe();
        informe.setId("inf-1");
        informe.setEstado("BORRADOR");
        Profesional profesional = new Profesional();
        profesional.setId("prof-1");
        profesional.setRol("PROFESIONAL");

        when(informeRepository.findById("inf-1")).thenReturn(Optional.of(informe));
        when(usuarioRepository.findById("prof-1")).thenReturn(Optional.of(profesional));
        when(informeRepository.save(any())).thenAnswer(invocation -> invocation.getArgument(0));

        var response = informeService.aprobarInforme("inf-1", "prof-1");

        assertEquals("APROBADO", response.getEstado());
        assertEquals("prof-1", informe.getAprobadoPorProfesionalId());
    }

    @Test
    void enviarInformeCorreoRegistraEnvioSiEstaAprobado() {
        Informe informe = new Informe();
        informe.setId("inf-1");
        informe.setEvaluacionId("eva-1");
        informe.setEstado("APROBADO");
        when(informeRepository.findById("inf-1")).thenReturn(Optional.of(informe));
        when(informeRepository.save(any())).thenAnswer(invocation -> invocation.getArgument(0));
        when(registroCorreoRepository.save(any())).thenAnswer(invocation -> invocation.getArgument(0));

        CorreoRequest request = new CorreoRequest();
        request.setCorreoDestinatario("familia@example.com");
        request.setMensaje("Informe aprobado");

        assertDoesNotThrow(() -> informeService.enviarInformeCorreo("inf-1", request));

        verify(servicioCorreo).enviarInforme("familia@example.com", informe);
        verify(registroCorreoRepository).save(any());
    }
}
