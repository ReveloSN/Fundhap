package com.fundasoftai.service;

import com.fundasoftai.dto.UsuarioRequest;
import com.fundasoftai.model.Profesional;
import com.fundasoftai.repository.UsuarioRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class UsuarioServiceImplTest {

    @Mock
    private UsuarioRepository usuarioRepository;

    @InjectMocks
    private UsuarioServiceImpl usuarioService;

    @Test
    void registrarUsuarioRechazaCorreoDuplicado() {
        UsuarioRequest request = new UsuarioRequest();
        request.setNombreCompleto("Ana Profesional");
        request.setCorreo("ana@fundasoft.org");
        request.setContrasena("123456");
        request.setRol("PROFESIONAL");
        request.setEspecialidad("Lenguaje");

        when(usuarioRepository.existsByCorreo("ana@fundasoft.org")).thenReturn(true);

        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> usuarioService.registrarUsuario(request));
        assertEquals("Correo ya registrado", exception.getMessage());
    }

    @Test
    void registrarUsuarioCreaProfesionalActivo() {
        UsuarioRequest request = new UsuarioRequest();
        request.setNombreCompleto("Ana Profesional");
        request.setCorreo("ana@fundasoft.org");
        request.setContrasena("123456");
        request.setRol("PROFESIONAL");
        request.setEspecialidad("Lenguaje");

        when(usuarioRepository.existsByCorreo("ana@fundasoft.org")).thenReturn(false);
        when(usuarioRepository.save(any())).thenAnswer(invocation -> {
            Profesional profesional = invocation.getArgument(0);
            profesional.setId("prof-1");
            return profesional;
        });

        var response = usuarioService.registrarUsuario(request);

        assertEquals("prof-1", response.getId());
        assertEquals("PROFESIONAL", response.getRol());
        assertTrue(response.getActivo());
    }
}
