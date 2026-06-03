package com.fundasoftai.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;

import java.util.List;

public class PreguntaRequest {

    @NotBlank
    private String texto;
    @NotBlank
    private String tipo;
    @Valid
    private List<OpcionRequest> opciones;

    public PreguntaRequest() {
    }

    public PreguntaRequest(String texto, String tipo, List<OpcionRequest> opciones) {
        this.texto = texto;
        this.tipo = tipo;
        this.opciones = opciones;
    }

    public String getTexto() {
        return texto;
    }

    public void setTexto(String texto) {
        this.texto = texto;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public List<OpcionRequest> getOpciones() {
        return opciones;
    }

    public void setOpciones(List<OpcionRequest> opciones) {
        this.opciones = opciones;
    }

    @Override
    public String toString() {
        return "PreguntaRequest{" +
                "texto='" + texto + '\'' +
                ", tipo='" + tipo + '\'' +
                ", opciones=" + opciones +
                '}';
    }
}
