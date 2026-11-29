package cl.duoc.ms_desafios.dto;

import jakarta.validation.constraints.*;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DesafioRequestDTO {

    @NotBlank(message = "El título es obligatorio")
    @Size(min = 3, max = 100, message = "El título debe tener entre 3 y 100 caracteres")
    private String titulo;

    @NotNull(message = "La asignatura es obligatoria")
    private Long asignaturaId;

    @NotNull(message = "Los intentos máximos son obligatorios")
    @Min(value = 1, message = "Debe permitir al menos 1 intento")
    @Max(value = 10, message = "No puede permitir más de 10 intentos")
    private Integer intentosMaximos;
}
