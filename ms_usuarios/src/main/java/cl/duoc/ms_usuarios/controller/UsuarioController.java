package cl.duoc.ms_usuarios.controller;

import cl.duoc.ms_usuarios.dto.*;
import cl.duoc.ms_usuarios.service.UsuarioService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/usuarios")
@RequiredArgsConstructor
public class UsuarioController {

    private final UsuarioService service;

    @GetMapping
    public ResponseEntity<List<UsuarioResponseDTO>> obtenerTodos() {
        return ResponseEntity.ok(service.obtenerTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<UsuarioResponseDTO> obtenerPorId(@PathVariable Long id) {
        return ResponseEntity.ok(service.obtenerPorId(id));
    }

    @PutMapping("/{id}/perfil")
    public ResponseEntity<UsuarioResponseDTO> actualizarPerfil(@PathVariable Long id,
                                                               @Valid @RequestBody PerfilRequestDTO dto) {
        return ResponseEntity.ok(service.actualizarPerfil(id, dto));
    }

    @PutMapping("/{id}/password")
    public ResponseEntity<Void> cambiarPassword(@PathVariable Long id,
                                                @Valid @RequestBody PasswordRequestDTO dto) {
        service.cambiarPassword(id, dto);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}/admin")
    public ResponseEntity<UsuarioResponseDTO> actualizarComoAdmin(@PathVariable Long id,
                                                                  @Valid @RequestBody AdminRequestDTO dto) {
        return ResponseEntity.ok(service.actualizarComoAdmin(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
