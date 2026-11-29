package cl.duoc.ms_desafios.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "preguntas")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Pregunta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "desafio_id")
    private Desafio desafio;

    @Column(nullable = false)
    private String enunciado;

    @Column(nullable = false)
    private String opcionA;

    @Column(nullable = false)
    private String opcionB;

    @Column(nullable = false)
    private String opcionC;

    @Column(nullable = false)
    private String opcionD;

    @Column(nullable = false, length = 1)
    private String respuestaCorrecta;
}
