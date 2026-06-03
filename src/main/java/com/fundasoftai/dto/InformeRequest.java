package com.fundasoftai.dto;

public class InformeRequest {

    private String contenido;
    private String comentariosProfesional;

    public InformeRequest() {
    }

    public InformeRequest(String contenido, String comentariosProfesional) {
        this.contenido = contenido;
        this.comentariosProfesional = comentariosProfesional;
    }

    public String getContenido() {
        return contenido;
    }

    public void setContenido(String contenido) {
        this.contenido = contenido;
    }

    public String getComentariosProfesional() {
        return comentariosProfesional;
    }

    public void setComentariosProfesional(String comentariosProfesional) {
        this.comentariosProfesional = comentariosProfesional;
    }

    @Override
    public String toString() {
        return "InformeRequest{" +
                "contenido='" + contenido + '\'' +
                ", comentariosProfesional='" + comentariosProfesional + '\'' +
                '}';
    }
}
