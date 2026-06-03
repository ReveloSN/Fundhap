package com.fundasoftai.service;

import com.fundasoftai.dto.CorreoRequest;
import com.fundasoftai.dto.InformeRequest;
import com.fundasoftai.dto.InformeResponse;

public interface InformeService {

    InformeResponse generarInformeIA(String evaluacionId);

    InformeResponse generarInformeManual(String evaluacionId, InformeRequest request);

    InformeResponse editarInforme(String informeId, InformeRequest request);

    InformeResponse aprobarInforme(String informeId, String profesionalId);

    void enviarInformeCorreo(String informeId, CorreoRequest request);

    byte[] descargarPDF(String informeId);
}
