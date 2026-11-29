package cl.duoc.ms_resultados.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PreguntaPautaDTO {
    private Long id;
    private String respuestaCorrecta;
}
