package cl.duoc.ms_desafios.dto;

import lombok.*;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PautaResponseDTO {
    private Long desafioId;
    private Long asignaturaId;
    private Integer intentosMaximos;
    private Boolean activo;
    private List<PreguntaResponseDTO> preguntas;
}
