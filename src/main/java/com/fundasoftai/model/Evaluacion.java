package com.fundasoftai.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;
import java.util.List;

@Document(collection = "evaluaciones")
public class Evaluacion {

    @Id
    private String id;
    private String pacienteId;
    private String profesionalId;
    private String testId;
    private String estado;
    private LocalDateTime fechaAsignacion;
    private List<Respuesta> respuestas;
    private Integer puntajeTotal;
    private String nivelResultado;
    private String observacionesIniciales;

    public Evaluacion() {
    }

    public Evaluacion(String id, String pacienteId, String profesionalId, String testId, String estado,
                      LocalDateTime fechaAsignacion, List<Respuesta> respuestas, Integer puntajeTotal,
                      String nivelResultado, String observacionesIniciales) {
        this.id = id;
        this.pacienteId = pacienteId;
        this.profesionalId = profesionalId;
        this.testId = testId;
        this.estado = estado;
        this.fechaAsignacion = fechaAsignacion;
        this.respuestas = respuestas;
        this.puntajeTotal = puntajeTotal;
        this.nivelResultado = nivelResultado;
        this.observacionesIniciales = observacionesIniciales;
    }

    public void calcularResultado() {
        if (respuestas == null) {
            puntajeTotal = 0;
            return;
        }
        puntajeTotal = respuestas.stream()
                .map(Respuesta::getPuntaje)
                .filter(puntaje -> puntaje != null)
                .mapToInt(Integer::intValue)
                .sum();
    }

    public void finalizarEvaluacion() {
        estado = "FINALIZADA";
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getPacienteId() {
        return pacienteId;
    }

    public void setPacienteId(String pacienteId) {
        this.pacienteId = pacienteId;
    }

    public String getProfesionalId() {
        return profesionalId;
    }

    public void setProfesionalId(String profesionalId) {
        this.profesionalId = profesionalId;
    }

    public String getTestId() {
        return testId;
    }

    public void setTestId(String testId) {
        this.testId = testId;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public LocalDateTime getFechaAsignacion() {
        return fechaAsignacion;
    }

    public void setFechaAsignacion(LocalDateTime fechaAsignacion) {
        this.fechaAsignacion = fechaAsignacion;
    }

    public List<Respuesta> getRespuestas() {
        return respuestas;
    }

    public void setRespuestas(List<Respuesta> respuestas) {
        this.respuestas = respuestas;
    }

    public Integer getPuntajeTotal() {
        return puntajeTotal;
    }

    public void setPuntajeTotal(Integer puntajeTotal) {
        this.puntajeTotal = puntajeTotal;
    }

    public String getNivelResultado() {
        return nivelResultado;
    }

    public void setNivelResultado(String nivelResultado) {
        this.nivelResultado = nivelResultado;
    }

    public String getObservacionesIniciales() {
        return observacionesIniciales;
    }

    public void setObservacionesIniciales(String observacionesIniciales) {
        this.observacionesIniciales = observacionesIniciales;
    }

    @Override
    public String toString() {
        return "Evaluacion{" +
                "id='" + id + '\'' +
                ", pacienteId='" + pacienteId + '\'' +
                ", profesionalId='" + profesionalId + '\'' +
                ", testId='" + testId + '\'' +
                ", estado='" + estado + '\'' +
                ", fechaAsignacion=" + fechaAsignacion +
                ", respuestas=" + respuestas +
                ", puntajeTotal=" + puntajeTotal +
                ", nivelResultado='" + nivelResultado + '\'' +
                ", observacionesIniciales='" + observacionesIniciales + '\'' +
                '}';
    }
}
