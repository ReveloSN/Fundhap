package com.fundasoftai.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class OpcionRequest {

    @NotBlank
    private String texto;
    @NotNull
    private Integer puntaje;

    public OpcionRequest() {
    }

    public OpcionRequest(String texto, Integer puntaje) {
        this.texto = texto;
        this.puntaje = puntaje;
    }

    public String getTexto() {
        return texto;
    }

    public void setTexto(String texto) {
        this.texto = texto;
    }

    public Integer getPuntaje() {
        return puntaje;
    }

    public void setPuntaje(Integer puntaje) {
        this.puntaje = puntaje;
    }

    @Override
    public String toString() {
        return "OpcionRequest{" +
                "texto='" + texto + '\'' +
                ", puntaje=" + puntaje +
                '}';
    }
}
