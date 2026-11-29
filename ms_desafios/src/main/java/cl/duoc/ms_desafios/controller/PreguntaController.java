package cl.duoc.ms_desafios.controller;

import cl.duoc.ms_desafios.dto.PreguntaEstudianteDTO;
import cl.duoc.ms_desafios.dto.PreguntaRequestDTO;
import cl.duoc.ms_desafios.dto.PreguntaResponseDTO;
import cl.duoc.ms_desafios.service.PreguntaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class PreguntaController {

    private final PreguntaService service;

    @PostMapping("/desafios/{desafioId}/preguntas")
    public ResponseEntity<PreguntaResponseDTO> crear(@PathVariable Long desafioId,
                                                     @Valid @RequestBody PreguntaRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.crear(desafioId, dto));
    }

    @GetMapping("/desafios/{desafioId}/preguntas")
    public ResponseEntity<List<PreguntaEstudianteDTO>> obtenerParaEstudiante(@PathVariable Long desafioId) {
        return ResponseEntity.ok(service.obtenerParaEstudiante(desafioId));
    }

    @PutMapping("/preguntas/{id}")
    public ResponseEntity<PreguntaResponseDTO> actualizar(@PathVariable Long id,
                                                          @Valid @RequestBody PreguntaRequestDTO dto) {
        return ResponseEntity.ok(service.actualizar(id, dto));
    }

    @DeleteMapping("/preguntas/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
