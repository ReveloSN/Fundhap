package com.fundasoftai.dto;

public class EvaluacionResponse {

    private String id;
    private String pacienteId;
    private String profesionalId;
    private String testId;
    private String estado;
    private Integer puntajeTotal;
    private String nivelResultado;

    public EvaluacionResponse() {
    }

    public EvaluacionResponse(String id, String pacienteId, String profesionalId, String testId, String estado,
                              Integer puntajeTotal, String nivelResultado) {
        this.id = id;
        this.pacienteId = pacienteId;
        this.profesionalId = profesionalId;
        this.testId = testId;
        this.estado = estado;
        this.puntajeTotal = puntajeTotal;
        this.nivelResultado = nivelResultado;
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

    @Override
    public String toString() {
        return "EvaluacionResponse{" +
                "id='" + id + '\'' +
                ", pacienteId='" + pacienteId + '\'' +
                ", profesionalId='" + profesionalId + '\'' +
                ", testId='" + testId + '\'' +
                ", estado='" + estado + '\'' +
                ", puntajeTotal=" + puntajeTotal +
                ", nivelResultado='" + nivelResultado + '\'' +
                '}';
    }
}
