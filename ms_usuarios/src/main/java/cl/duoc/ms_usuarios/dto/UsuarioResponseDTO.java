package cl.duoc.ms_usuarios.dto;

import cl.duoc.ms_usuarios.model.Rol;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UsuarioResponseDTO {
    private Long id;
    private String nombreUsuario;
    private String nombre;
    private String apellido;
    private Rol rol;
    private Boolean activo;
}
