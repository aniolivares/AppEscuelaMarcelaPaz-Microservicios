package cl.duoc.ms_desafios.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DesafioResponseDTO {
    private Long id;
    private String titulo;
    private Long asignaturaId;
    private String asignaturaNombre;
    private Integer intentosMaximos;
    private Boolean activo;
    private Long cantidadPreguntas;
}
