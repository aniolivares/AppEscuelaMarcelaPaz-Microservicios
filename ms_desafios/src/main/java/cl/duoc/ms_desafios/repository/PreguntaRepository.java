package cl.duoc.ms_desafios.repository;

import cl.duoc.ms_desafios.model.Pregunta;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface PreguntaRepository extends JpaRepository<Pregunta, Long> {
    List<Pregunta> findByDesafioIdOrderByIdAsc(Long desafioId);
    long countByDesafioId(Long desafioId);
}
