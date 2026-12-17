package cl.duoc.ms_usuarios.service;

import cl.duoc.ms_usuarios.dto.*;
import cl.duoc.ms_usuarios.exception.CredencialesInvalidasException;
import cl.duoc.ms_usuarios.exception.CuentaInactivaException;
import cl.duoc.ms_usuarios.exception.RecursoNoEncontradoException;
import cl.duoc.ms_usuarios.model.Rol;
import cl.duoc.ms_usuarios.model.Usuario;
import cl.duoc.ms_usuarios.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class UsuarioService {

    public static final List<String> PREGUNTAS = List.of(
            "¿Nombre de tu primera mascota?",
            "¿Ciudad donde naciste?",
            "¿Tu comida favorita?");

    private static final Logger log = LoggerFactory.getLogger(UsuarioService.class);
    private final UsuarioRepository repository;
    private final PasswordEncoder encoder;

    private UsuarioResponseDTO toResponse(Usuario u) {
        return UsuarioResponseDTO.builder()
                .id(u.getId())
                .nombreUsuario(u.getNombreUsuario())
                .nombre(u.getNombre())
                .apellido(u.getApellido())
                .rol(u.getRol())
                .activo(u.getActivo())
                .build();
    }

    private String normalizarUsuario(String nombreUsuario) {
        return nombreUsuario.trim().toLowerCase();
    }

    private String normalizarRespuesta(String respuesta) {
        return respuesta.trim().toLowerCase();
    }

    private Usuario buscar(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Usuario no encontrado con ID: " + id));
    }

    private Usuario buscarPorNombre(String nombreUsuario) {
        return repository.findByNombreUsuario(normalizarUsuario(nombreUsuario))
                .orElseThrow(() -> new RecursoNoEncontradoException("No existe el usuario " + nombreUsuario));
    }

    private boolean esUltimoAdmin(Usuario usuario) {
        return usuario.getRol() == Rol.ADMIN
                && usuario.getActivo()
                && repository.countByRolAndActivoTrue(Rol.ADMIN) <= 1;
    }

    public UsuarioResponseDTO login(LoginRequestDTO dto) {
        Usuario usuario = repository.findByNombreUsuario(normalizarUsuario(dto.getNombreUsuario()))
                .orElseThrow(() -> new CredencialesInvalidasException("Usuario o contraseña incorrectos"));
        if (!encoder.matches(dto.getPassword(), usuario.getPasswordHash())) {
            throw new CredencialesInvalidasException("Usuario o contraseña incorrectos");
        }
        if (!usuario.getActivo()) {
            throw new CuentaInactivaException("Tu cuenta aún no está activa. Pide al administrador que la active");
        }
        log.info("Inicio de sesión de {}", usuario.getNombreUsuario());
        return toResponse(usuario);
    }

    public UsuarioResponseDTO registrar(RegistroRequestDTO dto) {
        String nombreUsuario = normalizarUsuario(dto.getNombreUsuario());
        log.info("Registrando usuario {}", nombreUsuario);
        if (repository.existsByNombreUsuario(nombreUsuario)) {
            throw new RuntimeException("El usuario " + nombreUsuario + " ya existe");
        }
        if (!PREGUNTAS.contains(dto.getPreguntaSecreta())) {
            throw new RuntimeException("Debes elegir una de las preguntas secretas de la lista");
        }
        Usuario usuario = Usuario.builder()
                .nombreUsuario(nombreUsuario)
                .nombre(dto.getNombre().trim())
                .apellido(dto.getApellido().trim())
                .passwordHash(encoder.encode(dto.getPassword()))
                .rol(Rol.DOCENTE)
                .activo(false)
                .preguntaSecreta(dto.getPreguntaSecreta())
                .respuestaHash(encoder.encode(normalizarRespuesta(dto.getRespuestaSecreta())))
                .build();
        return toResponse(repository.save(usuario));
    }

    public PreguntaResponseDTO obtenerPregunta(String nombreUsuario) {
        return new PreguntaResponseDTO(buscarPorNombre(nombreUsuario).getPreguntaSecreta());
    }

    public void recuperar(RecuperarRequestDTO dto) {
        Usuario usuario = buscarPorNombre(dto.getNombreUsuario());
        if (!encoder.matches(normalizarRespuesta(dto.getRespuestaSecreta()), usuario.getRespuestaHash())) {
            throw new CredencialesInvalidasException("La respuesta secreta no es correcta");
        }
        log.info("Recuperando contraseña de {}", usuario.getNombreUsuario());
        usuario.setPasswordHash(encoder.encode(dto.getNuevaPassword()));
        repository.save(usuario);
    }

    public List<UsuarioResponseDTO> obtenerTodos() {
        return repository.findAllByOrderByActivoAscNombreUsuarioAsc().stream().map(this::toResponse).toList();
    }

    public UsuarioResponseDTO obtenerPorId(Long id) {
        return toResponse(buscar(id));
    }

    public UsuarioResponseDTO actualizarPerfil(Long id, PerfilRequestDTO dto) {
        log.info("Actualizando perfil del usuario ID {}", id);
        Usuario usuario = buscar(id);
        usuario.setNombre(dto.getNombre().trim());
        usuario.setApellido(dto.getApellido().trim());
        return toResponse(repository.save(usuario));
    }

    public void cambiarPassword(Long id, PasswordRequestDTO dto) {
        Usuario usuario = buscar(id);
        if (!encoder.matches(dto.getPasswordActual(), usuario.getPasswordHash())) {
            throw new CredencialesInvalidasException("La contraseña actual no es correcta");
        }
        log.info("Cambiando contraseña del usuario ID {}", id);
        usuario.setPasswordHash(encoder.encode(dto.getNuevaPassword()));
        repository.save(usuario);
    }

    public UsuarioResponseDTO actualizarComoAdmin(Long id, AdminRequestDTO dto) {
        log.info("Administrador actualiza usuario ID {}: rol {}, activo {}", id, dto.getRol(), dto.getActivo());
        Usuario usuario = buscar(id);
        boolean dejaDeSerAdmin = dto.getRol() != Rol.ADMIN || !dto.getActivo();
        if (dejaDeSerAdmin && esUltimoAdmin(usuario)) {
            throw new RuntimeException("Debe quedar al menos un administrador activo");
        }
        usuario.setRol(dto.getRol());
        usuario.setActivo(dto.getActivo());
        return toResponse(repository.save(usuario));
    }

    public void eliminar(Long id) {
        log.info("Eliminando usuario ID {}", id);
        Usuario usuario = buscar(id);
        if (esUltimoAdmin(usuario)) {
            throw new RuntimeException("Debe quedar al menos un administrador activo");
        }
        repository.delete(usuario);
    }
}
