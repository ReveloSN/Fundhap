package com.fundasoftai.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public class CorreoRequest {

    @NotBlank
    @Email
    private String correoDestinatario;
    private String mensaje;

    public CorreoRequest() {
    }

    public CorreoRequest(String correoDestinatario, String mensaje) {
        this.correoDestinatario = correoDestinatario;
        this.mensaje = mensaje;
    }

    public String getCorreoDestinatario() {
        return correoDestinatario;
    }

    public void setCorreoDestinatario(String correoDestinatario) {
        this.correoDestinatario = correoDestinatario;
    }

    public String getMensaje() {
        return mensaje;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }

    @Override
    public String toString() {
        return "CorreoRequest{" +
                "correoDestinatario='" + correoDestinatario + '\'' +
                ", mensaje='" + mensaje + '\'' +
                '}';
    }
}
