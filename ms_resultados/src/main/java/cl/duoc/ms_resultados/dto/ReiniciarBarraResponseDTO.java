package cl.duoc.ms_resultados.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ReiniciarBarraResponseDTO {
    private Long estudianteId;
    private Long asignaturaId;
    private Integer pokemonCanjeados;
}
