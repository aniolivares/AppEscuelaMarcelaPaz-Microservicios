package cl.duoc.ms_usuarios.config;

import cl.duoc.ms_usuarios.model.Rol;
import cl.duoc.ms_usuarios.model.Usuario;
import cl.duoc.ms_usuarios.repository.UsuarioRepository;
import cl.duoc.ms_usuarios.service.UsuarioService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;
import java.util.UUID;

@Configuration
public class DatosIniciales {

    private static final Logger log = LoggerFactory.getLogger(DatosIniciales.class);

    @Bean
    CommandLineRunner crearAdministrador(UsuarioRepository repository,
                                         PasswordEncoder encoder,
                                         @Value("${admin.password}") String adminPassword) {
        return args -> {
            if (!repository.existsByNombreUsuario("admin")) {
                Usuario admin = Usuario.builder()
                        .nombreUsuario("admin")
                        .nombre("Administrador")
                        .apellido("MPAZ")
                        .passwordHash(encoder.encode(adminPassword))
                        .rol(Rol.ADMIN)
                        .activo(true)
                        .preguntaSecreta(UsuarioService.PREGUNTAS.get(0))
                        .respuestaHash(encoder.encode(UUID.randomUUID().toString()))
                        .build();
                repository.save(admin);
                log.info("Usuario administrador creado");
            }
        };
    }
}
