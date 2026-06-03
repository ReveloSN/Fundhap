package com.fundasoftai.dto;

import java.time.LocalDateTime;

public class RegistroCorreoResponse {

    private String id;
    private String informeId;
    private String correoDestinatario;
    private String estado;
    private LocalDateTime fechaEnvio;

    public RegistroCorreoResponse() {
    }

    public RegistroCorreoResponse(String id, String informeId, String correoDestinatario, String estado, LocalDateTime fechaEnvio) {
        this.id = id;
        this.informeId = informeId;
        this.correoDestinatario = correoDestinatario;
        this.estado = estado;
        this.fechaEnvio = fechaEnvio;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getInformeId() {
        return informeId;
    }

    public void setInformeId(String informeId) {
        this.informeId = informeId;
    }

    public String getCorreoDestinatario() {
        return correoDestinatario;
    }

    public void setCorreoDestinatario(String correoDestinatario) {
        this.correoDestinatario = correoDestinatario;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public LocalDateTime getFechaEnvio() {
        return fechaEnvio;
    }

    public void setFechaEnvio(LocalDateTime fechaEnvio) {
        this.fechaEnvio = fechaEnvio;
    }

    @Override
    public String toString() {
        return "RegistroCorreoResponse{" +
                "id='" + id + '\'' +
                ", informeId='" + informeId + '\'' +
                ", correoDestinatario='" + correoDestinatario + '\'' +
                ", estado='" + estado + '\'' +
                ", fechaEnvio=" + fechaEnvio +
                '}';
    }
}
