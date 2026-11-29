package cl.duoc.ms_resultados.controller;

import cl.duoc.ms_resultados.dto.IntentoRequestDTO;
import cl.duoc.ms_resultados.dto.IntentoResponseDTO;
import cl.duoc.ms_resultados.dto.IntentoResultadoDTO;
import cl.duoc.ms_resultados.service.IntentoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/intentos")
@RequiredArgsConstructor
public class IntentoController {

    private final IntentoService service;

    @PostMapping
    public ResponseEntity<IntentoResultadoDTO> registrar(@Valid @RequestBody IntentoRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.registrar(dto));
    }

    @GetMapping
    public ResponseEntity<List<IntentoResponseDTO>> buscar(
            @RequestParam(required = false) Long estudianteId,
            @RequestParam(required = false) Long asignaturaId,
            @RequestParam(required = false) Long desafioId) {
        return ResponseEntity.ok(service.buscar(estudianteId, asignaturaId, desafioId));
    }
}
