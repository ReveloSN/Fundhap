package com.fundasoftai.service;

import com.fundasoftai.dto.CorreoRequest;
import com.fundasoftai.dto.InformeRequest;
import com.fundasoftai.dto.InformeResponse;
import com.fundasoftai.model.Evaluacion;
import com.fundasoftai.model.GeneradorInforme;
import com.fundasoftai.model.GeneradorInformeIA;
import com.fundasoftai.model.GeneradorInformeManual;
import com.fundasoftai.model.Informe;
import com.fundasoftai.model.Profesional;
import com.fundasoftai.model.RegistroCorreo;
import com.fundasoftai.model.Usuario;
import com.fundasoftai.repository.EvaluacionRepository;
import com.fundasoftai.repository.InformeRepository;
import com.fundasoftai.repository.RegistroCorreoRepository;
import com.fundasoftai.repository.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;

@Service
public class InformeServiceImpl implements InformeService {

    private static final String ESTADO_EVALUACION_RESULTADO_CALCULADO = "RESULTADO_CALCULADO";
    private static final String ESTADO_EVALUACION_INFORME_GENERADO = "INFORME_GENERADO";
    private static final String ESTADO_EVALUACION_INFORME_APROBADO = "INFORME_APROBADO";
    private static final String ESTADO_INFORME_BORRADOR = "BORRADOR";
    private static final String ESTADO_INFORME_APROBADO = "APROBADO";
    private static final String ESTADO_INFORME_ENVIADO = "ENVIADO";
    private static final String ROL_PROFESIONAL = "PROFESIONAL";

    private final InformeRepository informeRepository;
    private final EvaluacionRepository evaluacionRepository;
    private final UsuarioRepository usuarioRepository;
    private final RegistroCorreoRepository registroCorreoRepository;
    private final ServicioIA servicioIA;
    private final ServicioCorreo servicioCorreo;

    public InformeServiceImpl(InformeRepository informeRepository, EvaluacionRepository evaluacionRepository,
                              UsuarioRepository usuarioRepository, RegistroCorreoRepository registroCorreoRepository,
                              ServicioIA servicioIA, ServicioCorreo servicioCorreo) {
        this.informeRepository = informeRepository;
        this.evaluacionRepository = evaluacionRepository;
        this.usuarioRepository = usuarioRepository;
        this.registroCorreoRepository = registroCorreoRepository;
        this.servicioIA = servicioIA;
        this.servicioCorreo = servicioCorreo;
    }

    @Override
    public InformeResponse generarInformeIA(String evaluacionId) {
        Evaluacion evaluacion = buscarEvaluacionListaParaInforme(evaluacionId);
        GeneradorInforme generador;
        try {
            String borrador = servicioIA != null ? servicioIA.generarBorradorInforme(evaluacion) : null;
            generador = new GeneradorInformeIA(borrador);
        } catch (RuntimeException exception) {
            generador = new GeneradorInformeManual(
                    "Informe manual basico por falla de IA. Resultado: " + evaluacion.getNivelResultado() +
                            ". Este contenido debe ser completado y aprobado por un profesional.",
                    "Generado como alternativa por falla de IA."
            );
        }
        Informe informe = generador.generarInforme(evaluacion);
        informe.setEstado(ESTADO_INFORME_BORRADOR);
        Informe guardado = informeRepository.save(informe);
        evaluacion.setEstado(ESTADO_EVALUACION_INFORME_GENERADO);
        evaluacionRepository.save(evaluacion);
        return toResponse(guardado);
    }

    @Override
    public InformeResponse generarInformeManual(String evaluacionId, InformeRequest request) {
        Evaluacion evaluacion = buscarEvaluacionListaParaInforme(evaluacionId);
        if (request.getContenido() == null || request.getContenido().isBlank()) {
            throw new IllegalArgumentException("El contenido del informe manual es obligatorio");
        }
        GeneradorInforme generador = new GeneradorInformeManual(request.getContenido(), request.getComentariosProfesional());
        Informe informe = generador.generarInforme(evaluacion);
        Informe guardado = informeRepository.save(informe);
        evaluacion.setEstado(ESTADO_EVALUACION_INFORME_GENERADO);
        evaluacionRepository.save(evaluacion);
        return toResponse(guardado);
    }

    @Override
    public InformeResponse editarInforme(String informeId, InformeRequest request) {
        Informe informe = buscarInforme(informeId);
        if (request.getContenido() != null && !request.getContenido().isBlank()) {
            informe.editarContenido(request.getContenido());
        }
        informe.setComentariosProfesional(request.getComentariosProfesional());
        return toResponse(informeRepository.save(informe));
    }

    @Override
    public InformeResponse aprobarInforme(String informeId, String profesionalId) {
        Informe informe = buscarInforme(informeId);
        Usuario usuario = usuarioRepository.findById(profesionalId)
                .orElseThrow(() -> new IllegalArgumentException("Profesional no encontrado"));
        if (!(usuario instanceof Profesional) && !ROL_PROFESIONAL.equals(usuario.getRol())) {
            throw new IllegalArgumentException("Solo un profesional puede aprobar informes");
        }
        informe.aprobar();
        informe.setAprobadoPorProfesionalId(profesionalId);
        Informe guardado = informeRepository.save(informe);
        evaluacionRepository.findById(informe.getEvaluacionId()).ifPresent(evaluacion -> {
            evaluacion.setEstado(ESTADO_EVALUACION_INFORME_APROBADO);
            evaluacionRepository.save(evaluacion);
        });
        return toResponse(guardado);
    }

    @Override
    public void enviarInformeCorreo(String informeId, CorreoRequest request) {
        Informe informe = buscarInforme(informeId);
        if (!ESTADO_INFORME_APROBADO.equals(informe.getEstado())) {
            throw new IllegalArgumentException("No se puede enviar un informe no aprobado");
        }
        servicioCorreo.enviarInforme(request.getCorreoDestinatario(), informe);
        RegistroCorreo registroCorreo = new RegistroCorreo(null, informe.getId(), informe.getEvaluacionId(),
                request.getCorreoDestinatario(), ESTADO_INFORME_ENVIADO, LocalDateTime.now(), request.getMensaje());
        registroCorreoRepository.save(registroCorreo);
        informe.setEstado(ESTADO_INFORME_ENVIADO);
        informeRepository.save(informe);
    }

    @Override
    public byte[] descargarPDF(String informeId) {
        Informe informe = buscarInforme(informeId);
        String contenido = "PDF simulado - FundaSoft AI\n\nInforme: " + informe.getId() +
                "\nEvaluacion: " + informe.getEvaluacionId() +
                "\nEstado: " + informe.getEstado() +
                "\n\n" + informe.getContenido();
        return contenido.getBytes(StandardCharsets.UTF_8);
    }

    private Evaluacion buscarEvaluacionListaParaInforme(String evaluacionId) {
        Evaluacion evaluacion = evaluacionRepository.findById(evaluacionId)
                .orElseThrow(() -> new IllegalArgumentException("Evaluacion no encontrada"));
        if (!ESTADO_EVALUACION_RESULTADO_CALCULADO.equals(evaluacion.getEstado())) {
            throw new IllegalArgumentException("No se puede generar informe sin resultado calculado");
        }
        return evaluacion;
    }

    private Informe buscarInforme(String informeId) {
        return informeRepository.findById(informeId)
                .orElseThrow(() -> new IllegalArgumentException("Informe no encontrado"));
    }

    private InformeResponse toResponse(Informe informe) {
        return new InformeResponse(informe.getId(), informe.getEvaluacionId(), informe.getContenido(), informe.getEstado(),
                informe.getFechaAprobacion(), informe.getComentariosProfesional());
    }
}
