package com.fundasoftai.service;

import com.fundasoftai.dto.PacienteRequest;
import com.fundasoftai.dto.PacienteResponse;
import com.fundasoftai.model.Paciente;

import java.util.List;

public interface PacienteService {

    PacienteResponse registrarPaciente(PacienteRequest request);

    List<PacienteResponse> listarPacientes();

    Paciente buscarEntidadPorId(String id);

    PacienteResponse buscarPacientePorId(String id);

    PacienteResponse actualizarPaciente(String id, PacienteRequest request);
}
