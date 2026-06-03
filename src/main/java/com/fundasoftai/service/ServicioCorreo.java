package com.fundasoftai.service;

import com.fundasoftai.model.Informe;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class ServicioCorreo {

    @Value("${fundasoft.correo.simulado:true}")
    private boolean correoSimulado;

    public ServicioCorreo() {
    }

    public void enviarInforme(String destinatario, Informe informe) {
        System.out.println("Correo simulado enviado a " + destinatario + " con informe " + informe.getId());
    }

    public boolean isCorreoSimulado() {
        return correoSimulado;
    }

    public void setCorreoSimulado(boolean correoSimulado) {
        this.correoSimulado = correoSimulado;
    }
}
