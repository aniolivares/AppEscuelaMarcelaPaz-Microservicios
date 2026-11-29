package cl.duoc.ms_resultados.repository;

import cl.duoc.ms_resultados.model.PokemonGanado;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface PokemonGanadoRepository extends JpaRepository<PokemonGanado, Long> {

    List<PokemonGanado> findByEstudianteIdOrderByFechaAsc(Long estudianteId);

    List<PokemonGanado> findByEstudianteIdAndAsignaturaIdAndCanjeadoFalse(Long estudianteId, Long asignaturaId);
}
