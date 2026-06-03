package com.fundasoftai.model;

import org.springframework.data.annotation.TypeAlias;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "usuarios")
@TypeAlias("administrador")
public class Administrador extends Usuario {

    public Administrador() {
    }

    public Administrador(String id, String nombreCompleto, String correo, String contrasena, Boolean activo, String rol) {
        super(id, nombreCompleto, correo, contrasena, activo, rol);
    }

    public void registrarProfesional() {
    }

    public void gestionarUsuarios() {
    }

    @Override
    public String toString() {
        return "Administrador{" +
                "id='" + getId() + '\'' +
                ", nombreCompleto='" + getNombreCompleto() + '\'' +
                ", correo='" + getCorreo() + '\'' +
                ", activo=" + getActivo() +
                ", rol='" + getRol() + '\'' +
                '}';
    }
}
