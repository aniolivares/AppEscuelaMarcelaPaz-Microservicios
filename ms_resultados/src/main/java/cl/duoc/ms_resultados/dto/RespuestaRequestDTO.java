package cl.duoc.ms_resultados.dto;

import jakarta.validation.constraints.*;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RespuestaRequestDTO {

    @NotNull(message = "El id de la pregunta es obligatorio")
    private Long preguntaId;

    @NotBlank(message = "La respuesta es obligatoria")
    @Pattern(regexp = "A|B|C|D", message = "La respuesta debe ser A, B, C o D")
    private String respuesta;
}
