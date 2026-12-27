package com.example.appSpring_boot.controle;

import com.example.appSpring_boot.DataTrasferObject.usuario.UsuarioResponseDTO;
import com.example.appSpring_boot.DataTrasferObject.usuario.UsuarioUpdateDTO;
import com.example.appSpring_boot.models.Usuario;
import com.example.appSpring_boot.response.ApiResponse;
import com.example.appSpring_boot.services.UsuarioService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/usuarios")
public class UsuarioController {

    private final UsuarioService usuarioService;
    
    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @GetMapping
    public ResponseEntity<List<UsuarioResponseDTO>> listaDeUsuarios() {
        return ResponseEntity.ok(usuarioService.listUsuarios());
    }

    @GetMapping("/{id}")
    public ResponseEntity<UsuarioResponseDTO> getUsuarioPorId(@PathVariable Long id) {
        Usuario usuario = usuarioService.findById(id);

        UsuarioResponseDTO usuarioDTO = usuarioService.usuarioResponseDTO(usuario);

        return ResponseEntity.ok(usuarioDTO);
    }

    @GetMapping("/email")
    public ResponseEntity<?> findByEmail(@RequestParam String email) {
        Usuario usuario = usuarioService.listaUsuarioPorEmail(email);
        return ResponseEntity.ok(usuario);
    }

    @PatchMapping("/atualizar/{id}")
    public ResponseEntity<UsuarioResponseDTO> atualizarUsuario(@PathVariable Long id, @Valid @RequestBody UsuarioUpdateDTO usuarioUpdateDTO) {
        Usuario usuarioEntity = usuarioService.atualizarUsuario(id, usuarioUpdateDTO);

        UsuarioResponseDTO usuarioDTO = usuarioService.toUsuarioResponseDTO(usuarioEntity);

        return ResponseEntity.ok(usuarioDTO);
    }

    @DeleteMapping("/deletar/{id}")
    public ResponseEntity<ApiResponse> deleteProduto(@PathVariable Long id) {
        usuarioService.deletarUsuarioPorId(id);

        return ResponseEntity.status(HttpStatus.OK).body(
                new ApiResponse("Usuário deletado com sucesso!")
        );
    }
}
