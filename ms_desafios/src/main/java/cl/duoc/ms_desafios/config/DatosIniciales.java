package cl.duoc.ms_desafios.config;

import cl.duoc.ms_desafios.model.Asignatura;
import cl.duoc.ms_desafios.repository.AsignaturaRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import java.util.List;

@Configuration
public class DatosIniciales {

    private static final Logger log = LoggerFactory.getLogger(DatosIniciales.class);

    @Bean
    CommandLineRunner cargarAsignaturas(AsignaturaRepository repository) {
        return args -> {
            if (repository.count() == 0) {
                List<String> nombres = List.of(
                        "Lenguaje y Comunicación",
                        "Matemática",
                        "Ciencias Naturales",
                        "Historia, Geografía y Ciencias Sociales");
                nombres.forEach(n -> repository.save(Asignatura.builder().nombre(n).build()));
                log.info("Asignaturas iniciales cargadas: {}", nombres.size());
            }
        };
    }
}
