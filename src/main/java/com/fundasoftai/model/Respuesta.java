package com.fundasoftai.model;

public class Respuesta {

    private String id;
    private String preguntaId;
    private String opcionSeleccionada;
    private Integer puntaje;

    public Respuesta() {
    }

    public Respuesta(String id, String preguntaId, String opcionSeleccionada, Integer puntaje) {
        this.id = id;
        this.preguntaId = preguntaId;
        this.opcionSeleccionada = opcionSeleccionada;
        this.puntaje = puntaje;
    }

    public void guardarRespuesta() {
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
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
        return "Respuesta{" +
                "id='" + id + '\'' +
                ", preguntaId='" + preguntaId + '\'' +
                ", opcionSeleccionada='" + opcionSeleccionada + '\'' +
                ", puntaje=" + puntaje +
                '}';
    }
}
