package cl.duoc.ms_desafios.controller;

import cl.duoc.ms_desafios.dto.DesafioRequestDTO;
import cl.duoc.ms_desafios.dto.DesafioResponseDTO;
import cl.duoc.ms_desafios.dto.PautaResponseDTO;
import cl.duoc.ms_desafios.service.DesafioService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/desafios")
@RequiredArgsConstructor
public class DesafioController {

    private final DesafioService service;

    @PostMapping
    public ResponseEntity<DesafioResponseDTO> crear(@Valid @RequestBody DesafioRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.crear(dto));
    }

    @GetMapping
    public ResponseEntity<List<DesafioResponseDTO>> obtenerActivos(
            @RequestParam(required = false) Long asignaturaId) {
        return ResponseEntity.ok(service.obtenerActivos(asignaturaId));
    }

    @GetMapping("/{id}")
    public ResponseEntity<DesafioResponseDTO> obtenerPorId(@PathVariable Long id) {
        return ResponseEntity.ok(service.obtenerPorId(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<DesafioResponseDTO> actualizar(@PathVariable Long id,
                                                         @Valid @RequestBody DesafioRequestDTO dto) {
        return ResponseEntity.ok(service.actualizar(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> desactivar(@PathVariable Long id) {
        service.desactivar(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}/pauta")
    public ResponseEntity<PautaResponseDTO> obtenerPauta(@PathVariable Long id) {
        return ResponseEntity.ok(service.obtenerPauta(id));
    }
}
