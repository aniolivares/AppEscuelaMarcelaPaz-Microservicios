package cl.duoc.ms_desafios.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AsignaturaResponseDTO {
    private Long id;
    private String nombre;
}
