package com.fundasoftai.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class RespuestaRequest {

    @NotBlank
    private String preguntaId;
    @NotBlank
    private String opcionSeleccionada;
    @NotNull
    private Integer puntaje;

    public RespuestaRequest() {
    }

    public RespuestaRequest(String preguntaId, String opcionSeleccionada, Integer puntaje) {
        this.preguntaId = preguntaId;
        this.opcionSeleccionada = opcionSeleccionada;
        this.puntaje = puntaje;
    }

    public String getPreguntaId() {
        return preguntaId;
    }

    public void setPreguntaId(String preguntaId) {
        this.preguntaId = preguntaId;
    }

    public String getOpcionSeleccionada() {
        return opcionSeleccionada;
    }

    public void setOpcionSeleccionada(String opcionSeleccionada) {
        this.opcionSeleccionada = opcionSeleccionada;
    }

    public Integer getPuntaje() {
        return puntaje;
    }

    public void setPuntaje(Integer puntaje) {
        this.puntaje = puntaje;
    }

    @Override
    public String toString() {
        return "RespuestaRequest{" +
                "preguntaId='" + preguntaId + '\'' +
                ", opcionSeleccionada='" + opcionSeleccionada + '\'' +
                ", puntaje=" + puntaje +
                '}';
    }
}
