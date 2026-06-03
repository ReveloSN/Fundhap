package com.fundasoftai.service;

import com.fundasoftai.dto.LoginRequest;
import com.fundasoftai.dto.LoginResponse;
import com.fundasoftai.dto.UsuarioRequest;
import com.fundasoftai.dto.UsuarioResponse;
import com.fundasoftai.model.Usuario;
import com.fundasoftai.repository.UsuarioRepository;
import org.springframework.stereotype.Service;

@Service
public class AuthServiceImpl implements AuthService {

    private final UsuarioRepository usuarioRepository;
    private final UsuarioService usuarioService;

    public AuthServiceImpl(UsuarioRepository usuarioRepository, UsuarioService usuarioService) {
        this.usuarioRepository = usuarioRepository;
        this.usuarioService = usuarioService;
    }

    @Override
    public LoginResponse login(LoginRequest request) {
        Usuario usuario = usuarioRepository.findByCorreo(request.getCorreo())
                .orElseThrow(() -> new IllegalArgumentException("Credenciales invalidas"));
        if (!Boolean.TRUE.equals(usuario.getActivo()) || !usuario.getContrasena().equals(request.getContrasena())) {
            throw new IllegalArgumentException("Credenciales invalidas");
        }
        return new LoginResponse(generarToken(usuario), usuario.getRol(), usuario.getId(), usuario.getNombreCompleto());
    }

    @Override
    public UsuarioResponse registrarUsuario(UsuarioRequest request) {
        return usuarioService.registrarUsuario(request);
    }

    @Override
    public String generarToken(Usuario usuario) {
        return "token-simulado-" + usuario.getId();
    }
}
