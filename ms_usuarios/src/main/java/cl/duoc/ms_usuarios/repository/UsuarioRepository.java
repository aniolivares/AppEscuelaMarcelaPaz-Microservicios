package cl.duoc.ms_usuarios.repository;

import cl.duoc.ms_usuarios.model.Rol;
import cl.duoc.ms_usuarios.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    Optional<Usuario> findByNombreUsuario(String nombreUsuario);
    boolean existsByNombreUsuario(String nombreUsuario);
    long countByRolAndActivoTrue(Rol rol);
    List<Usuario> findAllByOrderByActivoAscNombreUsuarioAsc();
}
