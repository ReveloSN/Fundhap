package com.fundasoftai.service;

import com.fundasoftai.dto.PacienteRequest;
import com.fundasoftai.dto.PacienteResponse;
import com.fundasoftai.model.Paciente;
import com.fundasoftai.repository.PacienteRepository;
import com.fundasoftai.repository.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.Period;
import java.util.List;

@Service
public class PacienteServiceImpl implements PacienteService {

    private static final String ROL_PACIENTE = "PACIENTE";

    private final PacienteRepository pacienteRepository;
    private final UsuarioRepository usuarioRepository;

    public PacienteServiceImpl(PacienteRepository pacienteRepository, UsuarioRepository usuarioRepository) {
        this.pacienteRepository = pacienteRepository;
        this.usuarioRepository = usuarioRepository;
    }

    @Override
    public PacienteResponse registrarPaciente(PacienteRequest request) {
        if (usuarioRepository.existsByCorreo(request.getCorreo())) {
            throw new IllegalArgumentException("Correo ya registrado");
        }
        if (pacienteRepository.existsByNumeroDocumento(request.getNumeroDocumento())) {
            throw new IllegalArgumentException("Documento ya registrado");
        }
        Paciente paciente = new Paciente(null, request.getNombreCompleto(), request.getCorreo(), request.getContrasena(),
                true, ROL_PACIENTE, request.getFechaNacimiento(), request.getNumeroDocumento(),
                calcularEdad(request.getFechaNacimiento()), request.getCuidadorId());
        return toResponse(pacienteRepository.save(paciente));
    }

    @Override
    public List<PacienteResponse> listarPacientes() {
        return pacienteRepository.findAll().stream().map(this::toResponse).toList();
    }

    @Override
    public Paciente buscarEntidadPorId(String id) {
        return pacienteRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Paciente no encontrado"));
    }

    @Override
    public PacienteResponse buscarPacientePorId(String id) {
        return toResponse(buscarEntidadPorId(id));
    }

    @Override
    public PacienteResponse actualizarPaciente(String id, PacienteRequest request) {
        Paciente paciente = buscarEntidadPorId(id);
        pacienteRepository.findByNumeroDocumento(request.getNumeroDocumento())
                .filter(encontrado -> !encontrado.getId().equals(id))
                .ifPresent(encontrado -> {
                    throw new IllegalArgumentException("Documento ya registrado");
                });
        usuarioRepository.findByCorreo(request.getCorreo())
                .filter(encontrado -> !encontrado.getId().equals(id))
                .ifPresent(encontrado -> {
                    throw new IllegalArgumentException("Correo ya registrado");
                });
        paciente.setNombreCompleto(request.getNombreCompleto());
        paciente.setCorreo(request.getCorreo());
        paciente.setContrasena(request.getContrasena());
        paciente.setFechaNacimiento(request.getFechaNacimiento());
        paciente.setNumeroDocumento(request.getNumeroDocumento());
        paciente.setEdad(calcularEdad(request.getFechaNacimiento()));
        paciente.setCuidadorId(request.getCuidadorId());
        return toResponse(pacienteRepository.save(paciente));
    }

    private PacienteResponse toResponse(Paciente paciente) {
        return new PacienteResponse(paciente.getId(), paciente.getNombreCompleto(), paciente.getCorreo(),
                paciente.getNumeroDocumento(), paciente.getEdad(), paciente.getCuidadorId(), paciente.getActivo());
    }

    private Integer calcularEdad(LocalDate fechaNacimiento) {
        if (fechaNacimiento == null) {
            return null;
        }
        return Period.between(fechaNacimiento, LocalDate.now()).getYears();
    }
}
