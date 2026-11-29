package cl.duoc.ms_desafios.service;

import cl.duoc.ms_desafios.dto.EstudianteRequestDTO;
import cl.duoc.ms_desafios.dto.EstudianteResponseDTO;
import cl.duoc.ms_desafios.exception.RecursoNoEncontradoException;
import cl.duoc.ms_desafios.model.Estudiante;
import cl.duoc.ms_desafios.repository.EstudianteRepository;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class EstudianteService {

    private static final Logger log = LoggerFactory.getLogger(EstudianteService.class);
    private final EstudianteRepository repository;

    private EstudianteResponseDTO toResponse(Estudiante e) {
        return EstudianteResponseDTO.builder()
                .id(e.getId())
                .numeroLista(e.getNumeroLista())
                .nombre(e.getNombre())
                .apellido(e.getApellido())
                .build();
    }

    private Estudiante buscar(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Estudiante no encontrado con ID: " + id));
    }

    public EstudianteResponseDTO crear(EstudianteRequestDTO dto) {
        log.info("Creando estudiante N° {}", dto.getNumeroLista());
        if (repository.existsByNumeroLista(dto.getNumeroLista())) {
            throw new RuntimeException("Ya existe un estudiante con el número de lista " + dto.getNumeroLista());
        }
        Estudiante estudiante = Estudiante.builder()
                .numeroLista(dto.getNumeroLista())
                .nombre(dto.getNombre().trim())
                .apellido(dto.getApellido().trim())
                .build();
        return toResponse(repository.save(estudiante));
    }

    public List<EstudianteResponseDTO> obtenerTodos() {
        return repository.findAllByOrderByNumeroListaAsc().stream().map(this::toResponse).toList();
    }

    public EstudianteResponseDTO obtenerPorId(Long id) {
        return toResponse(buscar(id));
    }

    public EstudianteResponseDTO obtenerPorNumeroLista(Integer numeroLista) {
        return repository.findByNumeroLista(numeroLista)
                .map(this::toResponse)
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "No existe un estudiante con el número de lista " + numeroLista));
    }

    public EstudianteResponseDTO actualizar(Long id, EstudianteRequestDTO dto) {
        log.info("Actualizando estudiante ID {}", id);
        Estudiante existente = buscar(id);
        if (!existente.getNumeroLista().equals(dto.getNumeroLista())
                && repository.existsByNumeroLista(dto.getNumeroLista())) {
            throw new RuntimeException("Ya existe un estudiante con el número de lista " + dto.getNumeroLista());
        }
        existente.setNumeroLista(dto.getNumeroLista());
        existente.setNombre(dto.getNombre().trim());
        existente.setApellido(dto.getApellido().trim());
        return toResponse(repository.save(existente));
    }

    public void eliminar(Long id) {
        log.info("Eliminando estudiante ID {}", id);
        repository.delete(buscar(id));
    }
}
