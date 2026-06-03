package com.fundasoftai.service;

import com.fundasoftai.dto.CuidadorRequest;
import com.fundasoftai.dto.CuidadorResponse;
import com.fundasoftai.model.Cuidador;
import com.fundasoftai.model.Paciente;
import com.fundasoftai.repository.CuidadorRepository;
import com.fundasoftai.repository.PacienteRepository;
import org.springframework.stereotype.Service;

@Service
public class CuidadorServiceImpl implements CuidadorService {

    private static final String ROL_CUIDADOR = "CUIDADOR";

    private final CuidadorRepository cuidadorRepository;
    private final PacienteRepository pacienteRepository;

    public CuidadorServiceImpl(CuidadorRepository cuidadorRepository, PacienteRepository pacienteRepository) {
        this.cuidadorRepository = cuidadorRepository;
        this.pacienteRepository = pacienteRepository;
    }

    @Override
    public CuidadorResponse registrarCuidador(CuidadorRequest request) {
        if (cuidadorRepository.existsByCorreo(request.getCorreo())) {
            throw new IllegalArgumentException("Correo ya registrado");
        }
        Cuidador cuidador = new Cuidador(null, request.getNombreCompleto(), request.getCorreo(), request.getContrasena(),
                true, ROL_CUIDADOR, request.getTelefono(), request.getParentesco());
        return toResponse(cuidadorRepository.save(cuidador));
    }

    @Override
    public Cuidador buscarEntidadPorId(String id) {
        return cuidadorRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Cuidador no encontrado"));
    }

    @Override
    public void asociarCuidadorPaciente(String pacienteId, String cuidadorId) {
        Paciente paciente = pacienteRepository.findById(pacienteId)
                .orElseThrow(() -> new IllegalArgumentException("Paciente no encontrado"));
        buscarEntidadPorId(cuidadorId);
        paciente.setCuidadorId(cuidadorId);
        pacienteRepository.save(paciente);
    }

    private CuidadorResponse toResponse(Cuidador cuidador) {
        return new CuidadorResponse(cuidador.getId(), cuidador.getNombreCompleto(), cuidador.getCorreo(),
                cuidador.getTelefono(), cuidador.getParentesco());
    }
}
