package com.example.appSpring_boot.controle;

import com.example.appSpring_boot.models.Usuario;
import com.example.appSpring_boot.response.ApiResponse;
import com.example.appSpring_boot.services.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/usuarios")
public class UsuarioContoller {
    @Autowired
    private UsuarioService usuarioService;
    
    public UsuarioContoller(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getUsuarioPorId(@PathVariable Long id) {
        Usuario usuario = usuarioService.findById(id);
        return ResponseEntity.ok(usuario);
    }

    @GetMapping("/email")
    public ResponseEntity<?> findByEmail(@RequestParam String email) {
        Usuario usuario = usuarioService.listaUsuarioPorEmail(email);
        return ResponseEntity.ok(usuario);
    }

    @GetMapping
    public List<Usuario> usuarioList() {
        return usuarioService.listUsuarios();
    }

    @PatchMapping("/atualizar/{id}")
    public ResponseEntity<Usuario> atualizarUsuario(@PathVariable Long id,@RequestBody Usuario usuario) {
        Usuario usuarioEntity = usuarioService.atualizarUsuario(id, usuario);

        return ResponseEntity.ok(usuarioEntity);
    }

    @DeleteMapping("/deletar/{id}")
    public ResponseEntity<ApiResponse> deleteProduto(@PathVariable Long id) {
        usuarioService.deletarUsuarioPorId(id);

        return ResponseEntity.status(HttpStatus.OK).body(
                new ApiResponse("Usuário deletado com sucesso!")
        );
    }







}
