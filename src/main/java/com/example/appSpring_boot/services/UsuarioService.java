package com.example.appSpring_boot.services;

import com.example.appSpring_boot.DataTrasferObject.usuario.UsuarioResponseDTO;
import com.example.appSpring_boot.DataTrasferObject.usuario.UsuarioUpdateDTO;
import com.example.appSpring_boot.exceptions.DuplicateDataException;
import com.example.appSpring_boot.exceptions.RecursoNaoEncontradoException;
import com.example.appSpring_boot.models.Usuario;
import com.example.appSpring_boot.repository.UsuarioRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UsuarioService {

    @Autowired
    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = new BCryptPasswordEncoder();
    }

    public UsuarioResponseDTO usuarioResponseDTO(Usuario usuario) {
        return new UsuarioResponseDTO(
                usuario.getId(),
                usuario.getUserName(),
                usuario.getEmail()
        );
    }

    public Usuario cadastroUsuario(String userName, String email, String password) throws DuplicateDataException {
        if (usuarioRepository.existsByEmail(email)) {
            throw new DuplicateDataException("Email já cadastrado no sistema. Adicione um novo email para continuar.");
        }

        Usuario usuario = Usuario.builder()
                .userName(userName)
                .email(email)
                .password(passwordEncoder.encode(password))
                .build();

        return usuarioRepository.save(usuario);
    }

    public Usuario findById(Long id) {
        return usuarioRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Usuário com id " + id + " nao encontrado."));
    }

    public Usuario listaUsuarioPorEmail(String email) {
        return usuarioRepository.findByEmail(email)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Usuario com id " + email + " nao encontrado."));
    }

    @Transactional()
    public List<UsuarioResponseDTO> listUsuarios() {
        return usuarioRepository.findAll()
                .stream()
                .map(this::usuarioResponseDTO)
                .toList();
    }

    @Transactional
    public Usuario atualizarUsuario(Long id, UsuarioUpdateDTO usuarioUpdateDTO) {
        Usuario usuarioEntity = usuarioRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException(
                        "Usuário com id " + id + " não encontrado."));

        if (usuarioUpdateDTO.userName() != null && !usuarioUpdateDTO.userName().isBlank())
            usuarioEntity.setUserName(usuarioUpdateDTO.userName());

        if (usuarioUpdateDTO.email() != null && !usuarioUpdateDTO.email().isBlank())
            usuarioEntity.setEmail(usuarioUpdateDTO.email());

        return usuarioEntity;
    }

    public void deletarUsuarioPorId(Long id) {
        if (!usuarioRepository.existsById(id)) {
            throw new RecursoNaoEncontradoException("Usuario com " + id + " não encontrado");
        }

        usuarioRepository.deleteById(id);
    }

    public UsuarioResponseDTO toUsuarioResponseDTO(Usuario usuarioEntity) {
        return null;
    }
}
