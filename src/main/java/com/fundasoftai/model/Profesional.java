package com.fundasoftai.model;

import org.springframework.data.annotation.TypeAlias;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "usuarios")
@TypeAlias("profesional")
public class Profesional extends Usuario {

    private String especialidad;

    public Profesional() {
    }

    public Profesional(String id, String nombreCompleto, String correo, String contrasena, Boolean activo, String rol, String especialidad) {
        super(id, nombreCompleto, correo, contrasena, activo, rol);
        this.especialidad = especialidad;
    }

    public void registrarPaciente() {
    }

    public void asignarTest() {
    }

    public void aprobarInforme() {
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    @Override
    public String toString() {
        return "Profesional{" +
                "id='" + getId() + '\'' +
                ", nombreCompleto='" + getNombreCompleto() + '\'' +
                ", correo='" + getCorreo() + '\'' +
                ", activo=" + getActivo() +
                ", rol='" + getRol() + '\'' +
                ", especialidad='" + especialidad + '\'' +
                '}';
    }
}
