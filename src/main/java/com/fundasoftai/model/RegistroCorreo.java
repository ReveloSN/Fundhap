package com.fundasoftai.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Document(collection = "registros_correo")
public class RegistroCorreo {

    @Id
    private String id;
    private String informeId;
    private String evaluacionId;
    private String correoDestinatario;
    private String estado;
    private LocalDateTime fechaEnvio;
    private String mensaje;

    public RegistroCorreo() {
    }

    public RegistroCorreo(String id, String informeId, String evaluacionId, String correoDestinatario, String estado,
                          LocalDateTime fechaEnvio, String mensaje) {
        this.id = id;
        this.informeId = informeId;
        this.evaluacionId = evaluacionId;
        this.correoDestinatario = correoDestinatario;
        this.estado = estado;
        this.fechaEnvio = fechaEnvio;
        this.mensaje = mensaje;
    }

    public void registrarEnvioCorreo() {
        this.fechaEnvio = LocalDateTime.now();
        this.estado = "ENVIADO";
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getInformeId() {
        return informeId;
    }

    public void setInformeId(String informeId) {
        this.informeId = informeId;
    }

    public String getEvaluacionId() {
        return evaluacionId;
    }

    public void setEvaluacionId(String evaluacionId) {
        this.evaluacionId = evaluacionId;
    }

    public String getCorreoDestinatario() {
        return correoDestinatario;
    }

    public void setCorreoDestinatario(String correoDestinatario) {
        this.correoDestinatario = correoDestinatario;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public LocalDateTime getFechaEnvio() {
        return fechaEnvio;
    }

    public void setFechaEnvio(LocalDateTime fechaEnvio) {
        this.fechaEnvio = fechaEnvio;
    }

    public String getMensaje() {
        return mensaje;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }

    @Override
    public String toString() {
        return "RegistroCorreo{" +
                "id='" + id + '\'' +
                ", informeId='" + informeId + '\'' +
                ", evaluacionId='" + evaluacionId + '\'' +
                ", correoDestinatario='" + correoDestinatario + '\'' +
                ", estado='" + estado + '\'' +
                ", fechaEnvio=" + fechaEnvio +
                ", mensaje='" + mensaje + '\'' +
                '}';
    }
}
