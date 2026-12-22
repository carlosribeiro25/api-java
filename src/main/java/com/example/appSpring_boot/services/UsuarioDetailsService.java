package com.example.appSpring_boot.services;

import com.example.appSpring_boot.models.Usuario;
import com.example.appSpring_boot.repository.UsuarioRepository;
import org.jspecify.annotations.NonNull;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class UsuarioDetailsService implements UserDetailsService {

    private final UsuarioRepository usuarioRepository ;
    public UsuarioDetailsService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    @Override
    public UserDetails loadUserByUsername(@NonNull String login) throws UsernameNotFoundException {
        Usuario usuario = usuarioRepository.findByEmail(login)
                .or(() -> usuarioRepository.findByUserName(login))
                .orElseThrow(() -> new UsernameNotFoundException("Usuario nao encontrado."));
        return User.builder()
                .username(usuario.getUserName())
                .password(usuario.getPassword())
                .roles("User")
                .build();
    }
}
