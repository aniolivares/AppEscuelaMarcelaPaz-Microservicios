package cl.duoc.ms_desafios.repository;

import cl.duoc.ms_desafios.model.Estudiante;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface EstudianteRepository extends JpaRepository<Estudiante, Long> {
    Optional<Estudiante> findByNumeroLista(Integer numeroLista);
    boolean existsByNumeroLista(Integer numeroLista);
    List<Estudiante> findAllByOrderByNumeroListaAsc();
}
