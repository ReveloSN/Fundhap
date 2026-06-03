package com.fundasoftai.service;

import com.fundasoftai.dto.CuidadorRequest;
import com.fundasoftai.dto.CuidadorResponse;
import com.fundasoftai.model.Cuidador;

public interface CuidadorService {

    CuidadorResponse registrarCuidador(CuidadorRequest request);

    Cuidador buscarEntidadPorId(String id);

    void asociarCuidadorPaciente(String pacienteId, String cuidadorId);
}
