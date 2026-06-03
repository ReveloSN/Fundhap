package com.fundasoftai.dto;

import jakarta.validation.constraints.NotBlank;

public class EvaluacionRequest {

    @NotBlank
    private String pacienteId;
    @NotBlank
    private String profesionalId;
    @NotBlank
    private String testId;
    private String observacionesIniciales;

    public EvaluacionRequest() {
    }

    public EvaluacionRequest(String pacienteId, String profesionalId, String testId, String observacionesIniciales) {
        this.pacienteId = pacienteId;
        this.profesionalId = profesionalId;
        this.testId = testId;
        this.observacionesIniciales = observacionesIniciales;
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

    public String getObservacionesIniciales() {
        return observacionesIniciales;
    }

    public void setObservacionesIniciales(String observacionesIniciales) {
        this.observacionesIniciales = observacionesIniciales;
    }

    @Override
    public String toString() {
        return "EvaluacionRequest{" +
                "pacienteId='" + pacienteId + '\'' +
                ", profesionalId='" + profesionalId + '\'' +
                ", testId='" + testId + '\'' +
                ", observacionesIniciales='" + observacionesIniciales + '\'' +
                '}';
    }
}
