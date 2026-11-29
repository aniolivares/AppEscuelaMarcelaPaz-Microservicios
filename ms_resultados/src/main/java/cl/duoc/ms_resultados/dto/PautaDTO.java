package cl.duoc.ms_resultados.dto;

import lombok.*;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PautaDTO {
    private Long desafioId;
    private Long asignaturaId;
    private Integer intentosMaximos;
    private Boolean activo;
    private List<PreguntaPautaDTO> preguntas;
}
