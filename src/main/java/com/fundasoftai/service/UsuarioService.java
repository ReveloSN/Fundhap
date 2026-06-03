package com.fundasoftai.service;

import com.fundasoftai.dto.UsuarioRequest;
import com.fundasoftai.dto.UsuarioResponse;
import com.fundasoftai.model.Usuario;

import java.util.List;

public interface UsuarioService {

    UsuarioResponse registrarUsuario(UsuarioRequest request);

    List<UsuarioResponse> listarUsuarios();

    Usuario buscarEntidadPorId(String id);

    UsuarioResponse buscarUsuarioPorId(String id);

    UsuarioResponse actualizarUsuario(String id, UsuarioRequest request);

    void desactivarUsuario(String id);
}
