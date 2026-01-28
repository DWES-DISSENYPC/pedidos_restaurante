package com.example.demo.service;

import java.util.Collections;
import java.util.Optional;


import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.example.demo.model.Usuario;
import com.example.demo.repository.UsuarioRepository;

@Service
public class UsuarioDetailsService implements UserDetailsService{

    private final UsuarioRepository usuarioRepository;
    public UsuarioDetailsService (UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
     }

    @Override
    public UserDetails loadUserByUsername(String username) {
        
        Optional<Usuario> optional = usuarioRepository.findByUsername(username);
        if (optional.isEmpty()) {
            throw new UsernameNotFoundException ( "Usuario no encontrado" ); }
        Usuario usuario = optional.get();
        return org.springframework.security.core.userdetails.User.builder()
            .username(usuario.getUsername())
            .password(usuario.getPassword())
            .authorities(Collections.emptyList()) // Sin roles ni autoridades específicas
            .build();

    }

}
