package com.fundasoftai.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.List;

public class TestRequest {

    @NotBlank
    private String nombre;
    @NotBlank
    private String area;
    @NotNull
    private Integer edadMinima;
    @NotNull
    private Integer edadMaxima;
    @Valid
    private List<PreguntaRequest> preguntas;

    public TestRequest() {
    }

    public TestRequest(String nombre, String area, Integer edadMinima, Integer edadMaxima, List<PreguntaRequest> preguntas) {
        this.nombre = nombre;
        this.area = area;
        this.edadMinima = edadMinima;
        this.edadMaxima = edadMaxima;
        this.preguntas = preguntas;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getArea() {
        return area;
    }

    public void setArea(String area) {
        this.area = area;
    }

    public Integer getEdadMinima() {
        return edadMinima;
    }

    public void setEdadMinima(Integer edadMinima) {
        this.edadMinima = edadMinima;
    }

    public Integer getEdadMaxima() {
        return edadMaxima;
    }

    public void setEdadMaxima(Integer edadMaxima) {
        this.edadMaxima = edadMaxima;
    }

    public List<PreguntaRequest> getPreguntas() {
        return preguntas;
    }

    public void setPreguntas(List<PreguntaRequest> preguntas) {
        this.preguntas = preguntas;
    }

    @Override
    public String toString() {
        return "TestRequest{" +
                "nombre='" + nombre + '\'' +
                ", area='" + area + '\'' +
                ", edadMinima=" + edadMinima +
                ", edadMaxima=" + edadMaxima +
                ", preguntas=" + preguntas +
                '}';
    }
}
