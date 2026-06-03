package com.fundasoftai.service;

import com.fundasoftai.dto.UsuarioRequest;
import com.fundasoftai.dto.UsuarioResponse;
import com.fundasoftai.model.Administrador;
import com.fundasoftai.model.Cuidador;
import com.fundasoftai.model.Paciente;
import com.fundasoftai.model.Profesional;
import com.fundasoftai.model.Usuario;
import com.fundasoftai.repository.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.Period;
import java.util.List;
import java.util.Locale;
import java.util.Set;

@Service
public class UsuarioServiceImpl implements UsuarioService {

    private static final String ROL_ADMINISTRADOR = "ADMINISTRADOR";
    private static final String ROL_PROFESIONAL = "PROFESIONAL";
    private static final String ROL_CUIDADOR = "CUIDADOR";
    private static final String ROL_PACIENTE = "PACIENTE";
    private static final Set<String> ROLES_PERMITIDOS = Set.of(ROL_ADMINISTRADOR, ROL_PROFESIONAL, ROL_CUIDADOR, ROL_PACIENTE);

    private final UsuarioRepository usuarioRepository;

    public UsuarioServiceImpl(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    @Override
    public UsuarioResponse registrarUsuario(UsuarioRequest request) {
        if (usuarioRepository.existsByCorreo(request.getCorreo())) {
            throw new IllegalArgumentException("Correo ya registrado");
        }
        String rol = validarRol(request.getRol());
        Usuario usuario = crearUsuarioPorRol(request, rol);
        usuario.setActivo(true);
        return toResponse(usuarioRepository.save(usuario));
    }

    @Override
    public List<UsuarioResponse> listarUsuarios() {
        return usuarioRepository.findAll().stream().map(this::toResponse).toList();
    }

    @Override
    public Usuario buscarEntidadPorId(String id) {
        return usuarioRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Usuario no encontrado"));
    }

    @Override
    public UsuarioResponse buscarUsuarioPorId(String id) {
        return toResponse(buscarEntidadPorId(id));
    }

    @Override
    public UsuarioResponse actualizarUsuario(String id, UsuarioRequest request) {
        Usuario usuario = buscarEntidadPorId(id);
        usuarioRepository.findByCorreo(request.getCorreo())
                .filter(encontrado -> !encontrado.getId().equals(id))
                .ifPresent(encontrado -> {
                    throw new IllegalArgumentException("Correo ya registrado");
                });
        String rol = validarRol(request.getRol());
        usuario.setNombreCompleto(request.getNombreCompleto());
        usuario.setCorreo(request.getCorreo());
        usuario.setContrasena(request.getContrasena());
        usuario.setRol(rol);
        actualizarCamposEspecificos(usuario, request);
        return toResponse(usuarioRepository.save(usuario));
    }

    @Override
    public void desactivarUsuario(String id) {
        Usuario usuario = buscarEntidadPorId(id);
        usuario.setActivo(false);
        usuarioRepository.save(usuario);
    }

    private String validarRol(String rol) {
        if (rol == null) {
            throw new IllegalArgumentException("Rol invalido");
        }
        String rolNormalizado = rol.trim().toUpperCase(Locale.ROOT);
        if (!ROLES_PERMITIDOS.contains(rolNormalizado)) {
            throw new IllegalArgumentException("Rol invalido");
        }
        return rolNormalizado;
    }

    private Usuario crearUsuarioPorRol(UsuarioRequest request, String rol) {
        return switch (rol) {
            case ROL_ADMINISTRADOR -> new Administrador(null, request.getNombreCompleto(), request.getCorreo(),
                    request.getContrasena(), true, rol);
            case ROL_PROFESIONAL -> new Profesional(null, request.getNombreCompleto(), request.getCorreo(),
                    request.getContrasena(), true, rol, request.getEspecialidad());
            case ROL_CUIDADOR -> new Cuidador(null, request.getNombreCompleto(), request.getCorreo(),
                    request.getContrasena(), true, rol, request.getTelefono(), request.getParentesco());
            case ROL_PACIENTE -> new Paciente(null, request.getNombreCompleto(), request.getCorreo(),
                    request.getContrasena(), true, rol, request.getFechaNacimiento(), request.getNumeroDocumento(),
                    calcularEdad(request.getFechaNacimiento()), null);
            default -> throw new IllegalArgumentException("Rol invalido");
        };
    }

    private void actualizarCamposEspecificos(Usuario usuario, UsuarioRequest request) {
        if (usuario instanceof Profesional profesional) {
            profesional.setEspecialidad(request.getEspecialidad());
        }
        if (usuario instanceof Cuidador cuidador) {
            cuidador.setTelefono(request.getTelefono());
            cuidador.setParentesco(request.getParentesco());
        }
        if (usuario instanceof Paciente paciente) {
            paciente.setFechaNacimiento(request.getFechaNacimiento());
            paciente.setNumeroDocumento(request.getNumeroDocumento());
            paciente.setEdad(calcularEdad(request.getFechaNacimiento()));
        }
    }

    private UsuarioResponse toResponse(Usuario usuario) {
        return new UsuarioResponse(usuario.getId(), usuario.getNombreCompleto(), usuario.getCorreo(), usuario.getRol(), usuario.getActivo());
    }

    private Integer calcularEdad(LocalDate fechaNacimiento) {
        if (fechaNacimiento == null) {
            return null;
        }
        return Period.between(fechaNacimiento, LocalDate.now()).getYears();
    }
}
