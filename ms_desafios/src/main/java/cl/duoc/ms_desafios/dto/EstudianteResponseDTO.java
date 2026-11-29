package cl.duoc.ms_desafios.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EstudianteResponseDTO {
    private Long id;
    private Integer numeroLista;
    private String nombre;
    private String apellido;
}
