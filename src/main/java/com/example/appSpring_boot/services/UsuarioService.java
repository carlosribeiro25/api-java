package com.example.appSpring_boot.services;

import com.example.appSpring_boot.exceptions.RecursoNaoEncontradoException;
import com.example.appSpring_boot.models.Usuario;
import com.example.appSpring_boot.repository.UsuarioRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UsuarioService {

    @Autowired
    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = new BCryptPasswordEncoder();
    }

    public Usuario cadastroUsuario(String userName, String email, String password) {
        passwordEncoder.encode(password);
        Usuario usuario = Usuario.builder()
                .userName(userName)
                .email(email).password(passwordEncoder.encode(password))
                .build();

        return usuarioRepository.save(usuario);
    }

    public Optional<Usuario> findById(Long id) {
        return usuarioRepository.findById(id);
    }

    public Optional<Usuario> listaUsuarioPorEmail(String email) {
        return usuarioRepository.findByEmail(email);
    }

    public Optional<Usuario> buscaUserName(String userName) {
        return usuarioRepository.findByUserName(userName);
    }

    @Transactional
    public void atualizarUsuario(Long id, Usuario usuario) {
        Usuario usuarioEntity = usuarioRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException(
                        "Usuário com id " + id + " não encontrado."));

        if (usuario.getUserName() != null && !usuario.getUserName().isBlank()) {
            usuarioEntity.setUserName(usuario.getUserName());
        }

        if (usuario.getEmail() != null && !usuario.getEmail().isBlank()) {
            usuarioEntity.setEmail(usuario.getEmail());
        }

        if (usuario.getPassword() != null && !usuario.getPassword().isBlank()) {
            usuarioEntity.setPassword(passwordEncoder.encode(usuario.getPassword()));
        }

        usuarioRepository.save(usuarioEntity);
    }

    public void deletarUsuarioPorId(Long id) {
        if (!usuarioRepository.existsById(id)) {
            throw new RecursoNaoEncontradoException("Usuario com " + id + " não encontrado");
        }

        usuarioRepository.deleteById(id);
    }
}
