package cl.duoc.ms_desafios.service;

import cl.duoc.ms_desafios.dto.AsignaturaResponseDTO;
import cl.duoc.ms_desafios.repository.AsignaturaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AsignaturaService {

    private final AsignaturaRepository repository;

    public List<AsignaturaResponseDTO> obtenerTodas() {
        return repository.findAll().stream()
                .map(a -> AsignaturaResponseDTO.builder().id(a.getId()).nombre(a.getNombre()).build())
                .toList();
    }
}
