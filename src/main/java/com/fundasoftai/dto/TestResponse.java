package com.fundasoftai.dto;

public class TestResponse {

    private String id;
    private String nombre;
    private String area;
    private Integer edadMinima;
    private Integer edadMaxima;
    private Boolean activo;
    private Integer cantidadPreguntas;

    public TestResponse() {
    }

    public TestResponse(String id, String nombre, String area, Integer edadMinima, Integer edadMaxima, Boolean activo, Integer cantidadPreguntas) {
        this.id = id;
        this.nombre = nombre;
        this.area = area;
        this.edadMinima = edadMinima;
        this.edadMaxima = edadMaxima;
        this.activo = activo;
        this.cantidadPreguntas = cantidadPreguntas;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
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

    public Boolean getActivo() {
        return activo;
    }

    public void setActivo(Boolean activo) {
        this.activo = activo;
    }

    public Integer getCantidadPreguntas() {
        return cantidadPreguntas;
    }

    public void setCantidadPreguntas(Integer cantidadPreguntas) {
        this.cantidadPreguntas = cantidadPreguntas;
    }

    @Override
    public String toString() {
        return "TestResponse{" +
                "id='" + id + '\'' +
                ", nombre='" + nombre + '\'' +
                ", area='" + area + '\'' +
                ", edadMinima=" + edadMinima +
                ", edadMaxima=" + edadMaxima +
                ", activo=" + activo +
                ", cantidadPreguntas=" + cantidadPreguntas +
                '}';
    }
}
