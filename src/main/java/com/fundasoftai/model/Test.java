package com.fundasoftai.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.ArrayList;
import java.util.List;

@Document(collection = "tests")
public class Test {

    @Id
    private String id;
    private String nombre;
    private String area;
    private Integer edadMinima;
    private Integer edadMaxima;
    private Boolean activo;
    private List<Pregunta> preguntas;

    public Test() {
    }

    public Test(String id, String nombre, String area, Integer edadMinima, Integer edadMaxima, Boolean activo, List<Pregunta> preguntas) {
        this.id = id;
        this.nombre = nombre;
        this.area = area;
        this.edadMinima = edadMinima;
        this.edadMaxima = edadMaxima;
        this.activo = activo;
        this.preguntas = preguntas;
    }

    public void agregarPregunta(Pregunta pregunta) {
        if (preguntas == null) {
            preguntas = new ArrayList<>();
        }
        preguntas.add(pregunta);
    }

    public void editarTest() {
    }

    public Integer calcularPuntajeMaximo() {
        if (preguntas == null || preguntas.isEmpty()) {
            return 0;
        }
        return preguntas.stream()
                .mapToInt(pregunta -> {
                    if (pregunta.getOpciones() == null || pregunta.getOpciones().isEmpty()) {
                        return 0;
                    }
                    return pregunta.getOpciones().stream()
                            .map(Opcion::getPuntaje)
                            .filter(puntaje -> puntaje != null)
                            .mapToInt(Integer::intValue)
                            .max()
                            .orElse(0);
                })
                .sum();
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

    public List<Pregunta> getPreguntas() {
        return preguntas;
    }

    public void setPreguntas(List<Pregunta> preguntas) {
        this.preguntas = preguntas;
    }

    @Override
    public String toString() {
        return "Test{" +
                "id='" + id + '\'' +
                ", nombre='" + nombre + '\'' +
                ", area='" + area + '\'' +
                ", edadMinima=" + edadMinima +
                ", edadMaxima=" + edadMaxima +
                ", activo=" + activo +
                ", preguntas=" + preguntas +
                '}';
    }
}
