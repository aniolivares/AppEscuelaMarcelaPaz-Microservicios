package cl.duoc.ms_resultados.service;

import cl.duoc.ms_resultados.dto.PokemonGanadoResponseDTO;
import cl.duoc.ms_resultados.dto.ReiniciarBarraRequestDTO;
import cl.duoc.ms_resultados.dto.ReiniciarBarraResponseDTO;
import cl.duoc.ms_resultados.model.PokemonGanado;
import cl.duoc.ms_resultados.repository.PokemonGanadoRepository;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Random;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PokemonService {

    private static final Logger log = LoggerFactory.getLogger(PokemonService.class);
    private static final int TOTAL_POKEMON = 1025;

    private final PokemonGanadoRepository repository;
    private final Random random = new Random();

    private PokemonGanadoResponseDTO toResponse(PokemonGanado p) {
        return PokemonGanadoResponseDTO.builder()
                .id(p.getId())
                .estudianteId(p.getEstudianteId())
                .asignaturaId(p.getAsignaturaId())
                .desafioId(p.getDesafioId())
                .pokemonId(p.getPokemonId())
                .fecha(p.getFecha())
                .canjeado(p.getCanjeado())
                .build();
    }

    public Integer otorgar(Long estudianteId, Long asignaturaId, Long desafioId, Long intentoId) {
        Set<Integer> yaTiene = repository.findByEstudianteIdOrderByFechaAsc(estudianteId).stream()
                .map(PokemonGanado::getPokemonId)
                .collect(Collectors.toSet());

        if (yaTiene.size() >= TOTAL_POKEMON) {
            return null;
        }

        int pokemonId;
        do {
            pokemonId = random.nextInt(TOTAL_POKEMON) + 1;
        } while (yaTiene.contains(pokemonId));

        repository.save(PokemonGanado.builder()
                .estudianteId(estudianteId)
                .asignaturaId(asignaturaId)
                .desafioId(desafioId)
                .intentoId(intentoId)
                .pokemonId(pokemonId)
                .fecha(LocalDateTime.now())
                .canjeado(false)
                .build());
        log.info("Estudiante {} ganó el Pokémon {}", estudianteId, pokemonId);
        return pokemonId;
    }

    public List<PokemonGanadoResponseDTO> inventario(Long estudianteId) {
        return repository.findByEstudianteIdOrderByFechaAsc(estudianteId).stream()
                .map(this::toResponse)
                .toList();
    }

    @Transactional
    public ReiniciarBarraResponseDTO reiniciarBarra(ReiniciarBarraRequestDTO dto) {
        List<PokemonGanado> sinCanjear = repository
                .findByEstudianteIdAndAsignaturaIdAndCanjeadoFalse(dto.getEstudianteId(), dto.getAsignaturaId());
        sinCanjear.forEach(p -> p.setCanjeado(true));
        repository.saveAll(sinCanjear);
        log.info("Barra reiniciada: estudiante {}, asignatura {}, {} Pokémon canjeados",
                dto.getEstudianteId(), dto.getAsignaturaId(), sinCanjear.size());
        return ReiniciarBarraResponseDTO.builder()
                .estudianteId(dto.getEstudianteId())
                .asignaturaId(dto.getAsignaturaId())
                .pokemonCanjeados(sinCanjear.size())
                .build();
    }
}
