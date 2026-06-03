package com.fundasoftai.dto;

public class LoginResponse {

    private String token;
    private String rol;
    private String usuarioId;
    private String nombreCompleto;

    public LoginResponse() {
    }

    public LoginResponse(String token, String rol, String usuarioId, String nombreCompleto) {
        this.token = token;
        this.rol = rol;
        this.usuarioId = usuarioId;
        this.nombreCompleto = nombreCompleto;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public String getRol() {
        return rol;
    }

    public void setRol(String rol) {
        this.rol = rol;
    }

    public String getUsuarioId() {
        return usuarioId;
    }

    public void setUsuarioId(String usuarioId) {
        this.usuarioId = usuarioId;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public void setNombreCompleto(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }

    @Override
    public String toString() {
        return "LoginResponse{" +
                "token='" + token + '\'' +
                ", rol='" + rol + '\'' +
                ", usuarioId='" + usuarioId + '\'' +
                ", nombreCompleto='" + nombreCompleto + '\'' +
                '}';
    }
}
