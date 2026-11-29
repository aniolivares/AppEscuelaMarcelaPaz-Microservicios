package cl.duoc.ms_desafios.controller;

import cl.duoc.ms_desafios.dto.AsignaturaResponseDTO;
import cl.duoc.ms_desafios.service.AsignaturaService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/asignaturas")
@RequiredArgsConstructor
public class AsignaturaController {

    private final AsignaturaService service;

    @GetMapping
    public ResponseEntity<List<AsignaturaResponseDTO>> obtenerTodas() {
        return ResponseEntity.ok(service.obtenerTodas());
    }
}
