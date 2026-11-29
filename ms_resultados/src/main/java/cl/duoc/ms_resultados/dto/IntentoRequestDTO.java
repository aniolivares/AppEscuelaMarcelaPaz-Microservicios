package cl.duoc.ms_resultados.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import lombok.*;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class IntentoRequestDTO {

    @NotNull(message = "El estudiante es obligatorio")
    private Long estudianteId;

    @NotNull(message = "El desafío es obligatorio")
    private Long desafioId;

    @NotEmpty(message = "Debe enviar al menos una respuesta")
    private List<@Valid RespuestaRequestDTO> respuestas;
}
