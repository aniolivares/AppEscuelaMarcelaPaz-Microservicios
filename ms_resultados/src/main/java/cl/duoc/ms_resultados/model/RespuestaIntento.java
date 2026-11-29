package cl.duoc.ms_resultados.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "respuestas_intento")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RespuestaIntento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "intento_id")
    private Intento intento;

    @Column(nullable = false)
    private Long preguntaId;

    @Column(length = 1)
    private String respuestaDada;

    @Column(nullable = false)
    private Boolean esCorrecta;
}
