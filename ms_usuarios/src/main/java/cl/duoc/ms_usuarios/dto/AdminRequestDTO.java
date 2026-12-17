package cl.duoc.ms_usuarios.dto;

import cl.duoc.ms_usuarios.model.Rol;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AdminRequestDTO {

    @NotNull(message = "El rol es obligatorio")
    private Rol rol;

    @NotNull(message = "Debe indicar si la cuenta está activa")
    private Boolean activo;
}
