package cl.duoc.ms_resultados.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "pokemon_ganados")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PokemonGanado {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Long estudianteId;

    @Column(nullable = false)
    private Long asignaturaId;

    @Column(nullable = false)
    private Long desafioId;

    @Column(nullable = false)
    private Long intentoId;

    @Column(nullable = false)
    private Integer pokemonId;

    @Column(nullable = false)
    private LocalDateTime fecha;

    @Column(nullable = false)
    private Boolean canjeado;
}
