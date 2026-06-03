package com.fundasoftai.service;

import com.fundasoftai.model.Evaluacion;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class ServicioIA {

    @Value("${fundasoft.ai.simulada:true}")
    private boolean iaSimulada;

    public ServicioIA() {
    }

    public String generarBorradorInforme(Evaluacion evaluacion) {
        return "Informe preliminar generado con apoyo de IA. Este contenido debe ser revisado por un profesional. " +
                "Resultado del paciente: nivel " + evaluacion.getNivelResultado() +
                ", puntaje total " + evaluacion.getPuntajeTotal() + ". " +
                "La IA no realiza diagnosticos; solo entrega un borrador de apoyo para revision profesional.";
    }

    public boolean isIaSimulada() {
        return iaSimulada;
    }

    public void setIaSimulada(boolean iaSimulada) {
        this.iaSimulada = iaSimulada;
    }
}
