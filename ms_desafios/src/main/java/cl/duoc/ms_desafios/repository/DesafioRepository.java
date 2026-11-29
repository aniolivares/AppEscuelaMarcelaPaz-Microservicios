package cl.duoc.ms_desafios.repository;

import cl.duoc.ms_desafios.model.Desafio;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface DesafioRepository extends JpaRepository<Desafio, Long> {
    List<Desafio> findByActivoTrue();
    List<Desafio> findByAsignaturaIdAndActivoTrue(Long asignaturaId);
}
