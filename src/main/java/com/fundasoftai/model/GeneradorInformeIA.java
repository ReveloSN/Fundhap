package com.fundasoftai.model;

import java.time.LocalDateTime;

public class GeneradorInformeIA implements GeneradorInforme {

    private String borradorGenerado;

    public GeneradorInformeIA() {
    }

    public GeneradorInformeIA(String borradorGenerado) {
        this.borradorGenerado = borradorGenerado;
    }

    @Override
    public Informe generarInforme(Evaluacion evaluacion) {
        String contenido = borradorGenerado;
        if (contenido == null || contenido.isBlank()) {
            contenido = "Informe preliminar generado con apoyo de IA. Este contenido debe ser revisado por un profesional. " +
                    "Resultado del paciente: nivel " + evaluacion.getNivelResultado() + ", puntaje " + evaluacion.getPuntajeTotal() + ". " +
                    "Este borrador no constituye diagnostico medico.";
        }
        Informe informe = new Informe();
        informe.setEvaluacionId(evaluacion.getId());
        informe.setContenido(contenido);
        informe.setEstado("BORRADOR");
        informe.setFechaCreacion(LocalDateTime.now());
        return informe;
    }

    public String getBorradorGenerado() {
        return borradorGenerado;
    }

    public void setBorradorGenerado(String borradorGenerado) {
        this.borradorGenerado = borradorGenerado;
    }

    @Override
    public String toString() {
        return "GeneradorInformeIA{" +
                "borradorGenerado='" + borradorGenerado + '\'' +
                '}';
    }
}
