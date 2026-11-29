package cl.duoc.ms_resultados.controller;

import cl.duoc.ms_resultados.dto.PokemonGanadoResponseDTO;
import cl.duoc.ms_resultados.dto.ReiniciarBarraRequestDTO;
import cl.duoc.ms_resultados.dto.ReiniciarBarraResponseDTO;
import cl.duoc.ms_resultados.service.PokemonService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/pokemon")
@RequiredArgsConstructor
public class PokemonController {

    private final PokemonService service;

    @GetMapping
    public ResponseEntity<List<PokemonGanadoResponseDTO>> inventario(@RequestParam Long estudianteId) {
        return ResponseEntity.ok(service.inventario(estudianteId));
    }

    @PutMapping("/reiniciar")
    public ResponseEntity<ReiniciarBarraResponseDTO> reiniciarBarra(@Valid @RequestBody ReiniciarBarraRequestDTO dto) {
        return ResponseEntity.ok(service.reiniciarBarra(dto));
    }
}
