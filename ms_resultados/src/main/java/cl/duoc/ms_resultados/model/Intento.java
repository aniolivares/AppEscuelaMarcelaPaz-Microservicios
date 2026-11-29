package cl.duoc.ms_resultados.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "intentos")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Intento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Long estudianteId;

    @Column(nullable = false)
    private Long desafioId;

    @Column(nullable = false)
    private Long asignaturaId;

    @Column(nullable = false)
    private Integer correctas;

    @Column(nullable = false)
    private Integer total;

    @Column(nullable = false)
    private Integer porcentaje;

    @Column(nullable = false)
    private Boolean aprobado;

    @Column(nullable = false)
    private LocalDateTime fecha;
}
