package cl.duoc.ms_desafios.dto;

import jakarta.validation.constraints.*;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EstudianteRequestDTO {

    @NotNull(message = "El número de lista es obligatorio")
    @Min(value = 1, message = "El número de lista debe ser mayor a 0")
    @Max(value = 99, message = "El número de lista no puede ser mayor a 99")
    private Integer numeroLista;

    @NotBlank(message = "El nombre es obligatorio")
    @Size(min = 2, max = 50, message = "El nombre debe tener entre 2 y 50 caracteres")
    private String nombre;

    @NotBlank(message = "El apellido es obligatorio")
    @Size(min = 2, max = 50, message = "El apellido debe tener entre 2 y 50 caracteres")
    private String apellido;
}
