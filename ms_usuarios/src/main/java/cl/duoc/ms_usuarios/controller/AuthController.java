package cl.duoc.ms_usuarios.controller;

import cl.duoc.ms_usuarios.dto.*;
import cl.duoc.ms_usuarios.service.UsuarioService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UsuarioService service;

    @PostMapping("/login")
    public ResponseEntity<UsuarioResponseDTO> login(@Valid @RequestBody LoginRequestDTO dto) {
        return ResponseEntity.ok(service.login(dto));
    }

    @PostMapping("/registro")
    public ResponseEntity<UsuarioResponseDTO> registrar(@Valid @RequestBody RegistroRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.registrar(dto));
    }

    @GetMapping("/pregunta/{nombreUsuario}")
    public ResponseEntity<PreguntaResponseDTO> obtenerPregunta(@PathVariable String nombreUsuario) {
        return ResponseEntity.ok(service.obtenerPregunta(nombreUsuario));
    }

    @PostMapping("/recuperar")
    public ResponseEntity<Void> recuperar(@Valid @RequestBody RecuperarRequestDTO dto) {
        service.recuperar(dto);
        return ResponseEntity.noContent().build();
    }
}
