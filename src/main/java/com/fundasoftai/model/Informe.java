package com.fundasoftai.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Document(collection = "informes")
public class Informe {

    @Id
    private String id;
    private String evaluacionId;
    private String contenido;
    private String estado;
    private LocalDateTime fechaCreacion;
    private LocalDateTime fechaAprobacion;
    private String comentariosProfesional;
    private String aprobadoPorProfesionalId;

    public Informe() {
    }

    public Informe(String id, String evaluacionId, String contenido, String estado, LocalDateTime fechaCreacion,
                   LocalDateTime fechaAprobacion, String comentariosProfesional, String aprobadoPorProfesionalId) {
        this.id = id;
        this.evaluacionId = evaluacionId;
        this.contenido = contenido;
        this.estado = estado;
        this.fechaCreacion = fechaCreacion;
        this.fechaAprobacion = fechaAprobacion;
        this.comentariosProfesional = comentariosProfesional;
        this.aprobadoPorProfesionalId = aprobadoPorProfesionalId;
    }

    public void editarContenido(String contenido) {
        this.contenido = contenido;
        if (!"APROBADO".equals(this.estado)) {
            this.estado = "REVISADO";
        }
    }

    public void aprobar() {
        this.estado = "APROBADO";
        this.fechaAprobacion = LocalDateTime.now();
    }

    public void generarPDF() {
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

    public LocalDateTime getFechaCreacion() {
        return fechaCreacion;
    }

    public void setFechaCreacion(LocalDateTime fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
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

    public String getAprobadoPorProfesionalId() {
        return aprobadoPorProfesionalId;
    }

    public void setAprobadoPorProfesionalId(String aprobadoPorProfesionalId) {
        this.aprobadoPorProfesionalId = aprobadoPorProfesionalId;
    }

    @Override
    public String toString() {
        return "Informe{" +
                "id='" + id + '\'' +
                ", evaluacionId='" + evaluacionId + '\'' +
                ", contenido='" + contenido + '\'' +
                ", estado='" + estado + '\'' +
                ", fechaCreacion=" + fechaCreacion +
                ", fechaAprobacion=" + fechaAprobacion +
                ", comentariosProfesional='" + comentariosProfesional + '\'' +
                ", aprobadoPorProfesionalId='" + aprobadoPorProfesionalId + '\'' +
                '}';
    }
}
