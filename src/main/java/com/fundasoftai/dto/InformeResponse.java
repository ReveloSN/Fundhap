package com.fundasoftai.dto;

import java.time.LocalDateTime;

public class InformeResponse {

    private String id;
    private String evaluacionId;
    private String contenido;
    private String estado;
    private LocalDateTime fechaAprobacion;
    private String comentariosProfesional;

    public InformeResponse() {
    }

    public InformeResponse(String id, String evaluacionId, String contenido, String estado,
                           LocalDateTime fechaAprobacion, String comentariosProfesional) {
        this.id = id;
        this.evaluacionId = evaluacionId;
        this.contenido = contenido;
        this.estado = estado;
        this.fechaAprobacion = fechaAprobacion;
        this.comentariosProfesional = comentariosProfesional;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getEvaluacionId() {
        return evaluacionId;
    }

    public void setEvaluacionId(String evaluacionId) {
        this.evaluacionId = evaluacionId;
    }

    public String getContenido() {
        return contenido;
    }

    public void setContenido(String contenido) {
        this.contenido = contenido;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public LocalDateTime getFechaAprobacion() {
        return fechaAprobacion;
    }

    public void setFechaAprobacion(LocalDateTime fechaAprobacion) {
        this.fechaAprobacion = fechaAprobacion;
    }

    public String getComentariosProfesional() {
        return comentariosProfesional;
    }

    public void setComentariosProfesional(String comentariosProfesional) {
        this.comentariosProfesional = comentariosProfesional;
    }

    @Override
    public String toString() {
        return "InformeResponse{" +
                "id='" + id + '\'' +
                ", evaluacionId='" + evaluacionId + '\'' +
                ", contenido='" + contenido + '\'' +
                ", estado='" + estado + '\'' +
                ", fechaAprobacion=" + fechaAprobacion +
                ", comentariosProfesional='" + comentariosProfesional + '\'' +
                '}';
    }
}
