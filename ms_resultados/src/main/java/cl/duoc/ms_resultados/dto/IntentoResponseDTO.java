package cl.duoc.ms_resultados.dto;

import lombok.*;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class IntentoResponseDTO {
    private Long id;
    private Long estudianteId;
    private Long desafioId;
    private Long asignaturaId;
    private Integer correctas;
    private Integer total;
    private Integer porcentaje;
    private Boolean aprobado;
    private LocalDateTime fecha;
}
