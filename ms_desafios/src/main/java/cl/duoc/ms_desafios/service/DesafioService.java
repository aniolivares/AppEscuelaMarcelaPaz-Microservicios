package cl.duoc.ms_desafios.service;

import cl.duoc.ms_desafios.dto.DesafioRequestDTO;
import cl.duoc.ms_desafios.dto.DesafioResponseDTO;
import cl.duoc.ms_desafios.dto.PautaResponseDTO;
import cl.duoc.ms_desafios.exception.RecursoNoEncontradoException;
import cl.duoc.ms_desafios.model.Asignatura;
import cl.duoc.ms_desafios.model.Desafio;
import cl.duoc.ms_desafios.repository.AsignaturaRepository;
import cl.duoc.ms_desafios.repository.DesafioRepository;
import cl.duoc.ms_desafios.repository.PreguntaRepository;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class DesafioService {

    private static final Logger log = LoggerFactory.getLogger(DesafioService.class);
    private final DesafioRepository repository;
    private final AsignaturaRepository asignaturaRepository;
    private final PreguntaRepository preguntaRepository;
    private final PreguntaService preguntaService;

    private DesafioResponseDTO toResponse(Desafio d) {
        return DesafioResponseDTO.builder()
                .id(d.getId())
                .titulo(d.getTitulo())
                .asignaturaId(d.getAsignatura().getId())
                .asignaturaNombre(d.getAsignatura().getNombre())
                .intentosMaximos(d.getIntentosMaximos())
                .activo(d.getActivo())
                .cantidadPreguntas(preguntaRepository.countByDesafioId(d.getId()))
                .build();
    }

    Desafio buscar(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Desafío no encontrado con ID: " + id));
    }

    private Asignatura buscarAsignatura(Long asignaturaId) {
        return asignaturaRepository.findById(asignaturaId)
                .orElseThrow(() -> new RecursoNoEncontradoException("Asignatura no encontrada con ID: " + asignaturaId));
    }

    public DesafioResponseDTO crear(DesafioRequestDTO dto) {
        log.info("Creando desafío: {}", dto.getTitulo());
        Desafio desafio = Desafio.builder()
                .titulo(dto.getTitulo().trim())
                .asignatura(buscarAsignatura(dto.getAsignaturaId()))
                .intentosMaximos(dto.getIntentosMaximos())
                .activo(true)
                .build();
        return toResponse(repository.save(desafio));
    }

    public List<DesafioResponseDTO> obtenerActivos(Long asignaturaId) {
        List<Desafio> desafios = (asignaturaId == null)
                ? repository.findByActivoTrue()
                : repository.findByAsignaturaIdAndActivoTrue(asignaturaId);
        return desafios.stream().map(this::toResponse).toList();
    }

    public DesafioResponseDTO obtenerPorId(Long id) {
        return toResponse(buscar(id));
    }

    public DesafioResponseDTO actualizar(Long id, DesafioRequestDTO dto) {
        log.info("Actualizando desafío ID {}", id);
        Desafio existente = buscar(id);
        existente.setTitulo(dto.getTitulo().trim());
        existente.setAsignatura(buscarAsignatura(dto.getAsignaturaId()));
        existente.setIntentosMaximos(dto.getIntentosMaximos());
        return toResponse(repository.save(existente));
    }

    public void desactivar(Long id) {
        log.info("Desactivando desafío ID {}", id);
        Desafio existente = buscar(id);
        existente.setActivo(false);
        repository.save(existente);
    }

    public PautaResponseDTO obtenerPauta(Long id) {
        Desafio desafio = buscar(id);
        return PautaResponseDTO.builder()
                .desafioId(desafio.getId())
                .asignaturaId(desafio.getAsignatura().getId())
                .intentosMaximos(desafio.getIntentosMaximos())
                .activo(desafio.getActivo())
                .preguntas(preguntaService.obtenerCompletasPorDesafio(id))
                .build();
    }
}
