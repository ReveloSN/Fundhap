package com.fundasoftai.model;

import java.time.LocalDateTime;

public class GeneradorInformeManual implements GeneradorInforme {

    private String contenidoManual;
    private String comentariosProfesional;

    public GeneradorInformeManual() {
    }

    public GeneradorInformeManual(String contenidoManual, String comentariosProfesional) {
        this.contenidoManual = contenidoManual;
        this.comentariosProfesional = comentariosProfesional;
    }

    @Override
    public Informe generarInforme(Evaluacion evaluacion) {
        Informe informe = new Informe();
        informe.setEvaluacionId(evaluacion.getId());
        informe.setContenido(contenidoManual);
        informe.setComentariosProfesional(comentariosProfesional);
        informe.setEstado("BORRADOR");
        informe.setFechaCreacion(LocalDateTime.now());
        return informe;
    }

    public String getContenidoManual() {
        return contenidoManual;
    }

    public void setContenidoManual(String contenidoManual) {
        this.contenidoManual = contenidoManual;
    }

    public String getComentariosProfesional() {
        return comentariosProfesional;
    }

    public void setComentariosProfesional(String comentariosProfesional) {
        this.comentariosProfesional = comentariosProfesional;
    }

    @Override
    public String toString() {
        return "GeneradorInformeManual{" +
                "contenidoManual='" + contenidoManual + '\'' +
                ", comentariosProfesional='" + comentariosProfesional + '\'' +
                '}';
    }
}
