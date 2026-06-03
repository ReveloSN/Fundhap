package com.fundasoftai.model;

import org.springframework.data.annotation.TypeAlias;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDate;

@Document(collection = "usuarios")
@TypeAlias("paciente")
public class Paciente extends Usuario {

    private LocalDate fechaNacimiento;
    private String numeroDocumento;
    private Integer edad;
    private String cuidadorId;

    public Paciente() {
    }

    public Paciente(String id, String nombreCompleto, String correo, String contrasena, Boolean activo, String rol,
                    LocalDate fechaNacimiento, String numeroDocumento, Integer edad, String cuidadorId) {
        super(id, nombreCompleto, correo, contrasena, activo, rol);
        this.fechaNacimiento = fechaNacimiento;
        this.numeroDocumento = numeroDocumento;
        this.edad = edad;
        this.cuidadorId = cuidadorId;
    }

    public void responderTest() {
    }

    public LocalDate getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(LocalDate fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    public String getNumeroDocumento() {
        return numeroDocumento;
    }

    public void setNumeroDocumento(String numeroDocumento) {
        this.numeroDocumento = numeroDocumento;
    }

    public Integer getEdad() {
        return edad;
    }

    public void setEdad(Integer edad) {
        this.edad = edad;
    }

    public String getCuidadorId() {
        return cuidadorId;
    }

    public void setCuidadorId(String cuidadorId) {
        this.cuidadorId = cuidadorId;
    }

    @Override
    public String toString() {
        return "Paciente{" +
                "id='" + getId() + '\'' +
                ", nombreCompleto='" + getNombreCompleto() + '\'' +
                ", correo='" + getCorreo() + '\'' +
                ", activo=" + getActivo() +
                ", rol='" + getRol() + '\'' +
                ", fechaNacimiento=" + fechaNacimiento +
                ", numeroDocumento='" + numeroDocumento + '\'' +
                ", edad=" + edad +
                ", cuidadorId='" + cuidadorId + '\'' +
                '}';
    }
}
