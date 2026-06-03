package com.fundasoftai.model;

public class Opcion {

    private String id;
    private String texto;
    private Integer puntaje;

    public Opcion() {
    }

    public Opcion(String id, String texto, Integer puntaje) {
        this.id = id;
        this.texto = texto;
        this.puntaje = puntaje;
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

    public Integer getPuntaje() {
        return puntaje;
    }

    public void setPuntaje(Integer puntaje) {
        this.puntaje = puntaje;
    }

    @Override
    public String toString() {
        return "Opcion{" +
                "id='" + id + '\'' +
                ", texto='" + texto + '\'' +
                ", puntaje=" + puntaje +
                '}';
    }
}
