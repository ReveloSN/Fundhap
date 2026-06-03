package com.fundasoftai.dto;

public class PacienteResponse {

    private String id;
    private String nombreCompleto;
    private String correo;
    private String numeroDocumento;
    private Integer edad;
    private String cuidadorId;
    private Boolean activo;

    public PacienteResponse() {
    }

    public PacienteResponse(String id, String nombreCompleto, String correo, String numeroDocumento, Integer edad, String cuidadorId, Boolean activo) {
        this.id = id;
        this.nombreCompleto = nombreCompleto;
        this.correo = correo;
        this.numeroDocumento = numeroDocumento;
        this.edad = edad;
        this.cuidadorId = cuidadorId;
        this.activo = activo;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public void setNombreCompleto(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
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

    public Boolean getActivo() {
        return activo;
    }

    public void setActivo(Boolean activo) {
        this.activo = activo;
    }

    @Override
    public String toString() {
        return "PacienteResponse{" +
                "id='" + id + '\'' +
                ", nombreCompleto='" + nombreCompleto + '\'' +
                ", correo='" + correo + '\'' +
                ", numeroDocumento='" + numeroDocumento + '\'' +
                ", edad=" + edad +
                ", cuidadorId='" + cuidadorId + '\'' +
                ", activo=" + activo +
                '}';
    }
}
