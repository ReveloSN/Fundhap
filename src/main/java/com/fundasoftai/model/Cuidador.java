package com.fundasoftai.model;

import org.springframework.data.annotation.TypeAlias;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "usuarios")
@TypeAlias("cuidador")
public class Cuidador extends Usuario {

    private String telefono;
    private String parentesco;

    public Cuidador() {
    }

    public Cuidador(String id, String nombreCompleto, String correo, String contrasena, Boolean activo, String rol, String telefono, String parentesco) {
        super(id, nombreCompleto, correo, contrasena, activo, rol);
        this.telefono = telefono;
        this.parentesco = parentesco;
    }

    public void recibirInforme() {
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getParentesco() {
        return parentesco;
    }

    public void setParentesco(String parentesco) {
        this.parentesco = parentesco;
    }

    @Override
    public String toString() {
        return "Cuidador{" +
                "id='" + getId() + '\'' +
                ", nombreCompleto='" + getNombreCompleto() + '\'' +
                ", correo='" + getCorreo() + '\'' +
                ", activo=" + getActivo() +
                ", rol='" + getRol() + '\'' +
                ", telefono='" + telefono + '\'' +
                ", parentesco='" + parentesco + '\'' +
                '}';
    }
}
