package com.fundasoftai.service;

import com.fundasoftai.dto.LoginRequest;
import com.fundasoftai.dto.UsuarioRequest;
import com.fundasoftai.dto.LoginResponse;
import com.fundasoftai.dto.UsuarioResponse;
import com.fundasoftai.model.Usuario;

public interface AuthService {

    LoginResponse login(LoginRequest request);

    UsuarioResponse registrarUsuario(UsuarioRequest request);

    String generarToken(Usuario usuario);
}
