package com.fundasoftai.dto;

import jakarta.validation.Valid;

import java.util.List;

public class RegistrarRespuestasRequest {

    @Valid
    private List<RespuestaRequest> respuestas;

    public RegistrarRespuestasRequest() {
    }

    public RegistrarRespuestasRequest(List<RespuestaRequest> respuestas) {
        this.respuestas = respuestas;
    }

    public List<RespuestaRequest> getRespuestas() {
        return respuestas;
    }

    public void setRespuestas(List<RespuestaRequest> respuestas) {
        this.respuestas = respuestas;
    }

    @Override
    public String toString() {
        return "RegistrarRespuestasRequest{" +
                "respuestas=" + respuestas +
                '}';
    }
}
