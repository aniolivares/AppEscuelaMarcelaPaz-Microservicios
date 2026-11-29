package cl.duoc.ms_resultados.dto;

import lombok.*;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PokemonGanadoResponseDTO {
    private Long id;
    private Long estudianteId;
    private Long asignaturaId;
    private Long desafioId;
    private Integer pokemonId;
    private LocalDateTime fecha;
    private Boolean canjeado;
}
