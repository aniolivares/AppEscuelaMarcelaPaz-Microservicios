package cl.duoc.ms_resultados.repository;

import cl.duoc.ms_resultados.model.Intento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

public interface IntentoRepository extends JpaRepository<Intento, Long> {

    long countByEstudianteIdAndDesafioId(Long estudianteId, Long desafioId);

    boolean existsByEstudianteIdAndDesafioIdAndAprobadoTrue(Long estudianteId, Long desafioId);

    @Query("SELECT i FROM Intento i "
            + "WHERE (:estudianteId IS NULL OR i.estudianteId = :estudianteId) "
            + "AND (:asignaturaId IS NULL OR i.asignaturaId = :asignaturaId) "
            + "AND (:desafioId IS NULL OR i.desafioId = :desafioId) "
            + "ORDER BY i.fecha DESC")
    List<Intento> buscar(@Param("estudianteId") Long estudianteId,
                         @Param("asignaturaId") Long asignaturaId,
                         @Param("desafioId") Long desafioId);
}
