package cl.duoc.ms_desafios.service;

import cl.duoc.ms_desafios.dto.PreguntaEstudianteDTO;
import cl.duoc.ms_desafios.dto.PreguntaRequestDTO;
import cl.duoc.ms_desafios.dto.PreguntaResponseDTO;
import cl.duoc.ms_desafios.exception.RecursoNoEncontradoException;
import cl.duoc.ms_desafios.model.Desafio;
import cl.duoc.ms_desafios.model.Pregunta;
import cl.duoc.ms_desafios.repository.DesafioRepository;
import cl.duoc.ms_desafios.repository.PreguntaRepository;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PreguntaService {

    private static final Logger log = LoggerFactory.getLogger(PreguntaService.class);
    private final PreguntaRepository repository;
    private final DesafioRepository desafioRepository;

    private PreguntaResponseDTO toResponse(Pregunta p) {
        return PreguntaResponseDTO.builder()
                .id(p.getId())
                .desafioId(p.getDesafio().getId())
                .enunciado(p.getEnunciado())
                .opcionA(p.getOpcionA())
                .opcionB(p.getOpcionB())
                .opcionC(p.getOpcionC())
                .opcionD(p.getOpcionD())
                .respuestaCorrecta(p.getRespuestaCorrecta())
                .build();
    }

    private PreguntaEstudianteDTO toEstudiante(Pregunta p) {
        return PreguntaEstudianteDTO.builder()
                .id(p.getId())
                .enunciado(p.getEnunciado())
                .opcionA(p.getOpcionA())
                .opcionB(p.getOpcionB())
                .opcionC(p.getOpcionC())
                .opcionD(p.getOpcionD())
                .build();
    }

    private Pregunta buscar(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Pregunta no encontrada con ID: " + id));
    }

    private void copiarDatos(PreguntaRequestDTO dto, Pregunta p) {
        p.setEnunciado(dto.getEnunciado().trim());
        p.setOpcionA(dto.getOpcionA().trim());
        p.setOpcionB(dto.getOpcionB().trim());
        p.setOpcionC(dto.getOpcionC().trim());
        p.setOpcionD(dto.getOpcionD().trim());
        p.setRespuestaCorrecta(dto.getRespuestaCorrecta());
    }

    public PreguntaResponseDTO crear(Long desafioId, PreguntaRequestDTO dto) {
        log.info("Agregando pregunta al desafío ID {}", desafioId);
        Desafio desafio = desafioRepository.findById(desafioId)
                .orElseThrow(() -> new RecursoNoEncontradoException("Desafío no encontrado con ID: " + desafioId));
        Pregunta pregunta = new Pregunta();
        pregunta.setDesafio(desafio);
        copiarDatos(dto, pregunta);
        return toResponse(repository.save(pregunta));
    }

    public List<PreguntaEstudianteDTO> obtenerParaEstudiante(Long desafioId) {
        if (!desafioRepository.existsById(desafioId)) {
            throw new RecursoNoEncontradoException("Desafío no encontrado con ID: " + desafioId);
        }
        return repository.findByDesafioIdOrderByIdAsc(desafioId).stream().map(this::toEstudiante).toList();
    }

    public List<PreguntaResponseDTO> obtenerCompletasPorDesafio(Long desafioId) {
        return repository.findByDesafioIdOrderByIdAsc(desafioId).stream().map(this::toResponse).toList();
    }

    public PreguntaResponseDTO actualizar(Long id, PreguntaRequestDTO dto) {
        log.info("Actualizando pregunta ID {}", id);
        Pregunta existente = buscar(id);
        copiarDatos(dto, existente);
        return toResponse(repository.save(existente));
    }

    public void eliminar(Long id) {
        log.info("Eliminando pregunta ID {}", id);
        repository.delete(buscar(id));
    }
}
