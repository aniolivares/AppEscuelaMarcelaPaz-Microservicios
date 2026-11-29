package cl.duoc.ms_desafios.dto;

import jakarta.validation.constraints.*;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PreguntaRequestDTO {

    @NotBlank(message = "El enunciado es obligatorio")
    @Size(max = 255, message = "El enunciado no puede superar 255 caracteres")
    private String enunciado;

    @NotBlank(message = "La opción A es obligatoria")
    private String opcionA;

    @NotBlank(message = "La opción B es obligatoria")
    private String opcionB;

    @NotBlank(message = "La opción C es obligatoria")
    private String opcionC;

    @NotBlank(message = "La opción D es obligatoria")
    private String opcionD;

    @NotBlank(message = "La respuesta correcta es obligatoria")
    @Pattern(regexp = "A|B|C|D", message = "La respuesta correcta debe ser A, B, C o D")
    private String respuestaCorrecta;
}
