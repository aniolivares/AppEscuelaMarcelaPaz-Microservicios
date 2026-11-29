package cl.duoc.ms_desafios.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "desafios")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Desafio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String titulo;

    @ManyToOne(optional = false)
    @JoinColumn(name = "asignatura_id")
    private Asignatura asignatura;

    @Column(nullable = false)
    private Integer intentosMaximos;

    @Column(nullable = false)
    private Boolean activo;
}
