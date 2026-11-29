package cl.duoc.ms_resultados.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class IntentoResultadoDTO {
    private Long intentoId;
    private Integer correctas;
    private Integer total;
    private Integer porcentaje;
    private Boolean aprobado;
    private Integer intentosUsados;
    private Integer intentosRestantes;
    private Integer pokemonId;
}
