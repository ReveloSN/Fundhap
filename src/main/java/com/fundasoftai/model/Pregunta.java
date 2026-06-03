package com.fundasoftai.model;

import java.util.List;

public class Pregunta {

    private String id;
    private String texto;
    private String tipo;
    private List<Opcion> opciones;

    public Pregunta() {
    }

    public Pregunta(String id, String texto, String tipo, List<Opcion> opciones) {
        this.id = id;
        this.texto = texto;
        this.tipo = tipo;
        this.opciones = opciones;
    }

    public Boolean validarRespuesta(Respuesta respuesta) {
        if (respuesta == null || respuesta.getOpcionSeleccionada() == null || opciones == null) {
            return false;
        }
        return opciones.stream().anyMatch(opcion -> respuesta.getOpcionSeleccionada().equals(opcion.getId()));
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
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

    public List<Opcion> getOpciones() {
        return opciones;
    }

    public void setOpciones(List<Opcion> opciones) {
        this.opciones = opciones;
    }

    @Override
    public String toString() {
        return "Pregunta{" +
                "id='" + id + '\'' +
                ", texto='" + texto + '\'' +
                ", tipo='" + tipo + '\'' +
                ", opciones=" + opciones +
                '}';
    }
}
