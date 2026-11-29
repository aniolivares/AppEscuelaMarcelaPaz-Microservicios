package cl.duoc.ms_resultados.dto;

import jakarta.validation.constraints.NotNull;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ReiniciarBarraRequestDTO {

    @NotNull(message = "El estudiante es obligatorio")
    private Long estudianteId;

    @NotNull(message = "La asignatura es obligatoria")
    private Long asignaturaId;
}
