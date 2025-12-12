package com.example.barber.service;

import com.example.barber.model.Usuario;
import com.example.barber.repository.UsuarioRepository;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    private final UsuarioRepository usuarioRepository;

    public CustomUserDetailsService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        // Buscamos por correo
        Usuario usuario = usuarioRepository.findByCorreo(username)
                .orElseThrow(() -> new UsernameNotFoundException("Usuario no encontrado: " + username));

        // Si no tiene rol, lo dejamos como ROLE_USER
        String rol = usuario.getRol();
        if (rol == null || rol.isBlank()) {
            rol = "ROLE_USER";
        }

        // Devolvemos un UserDetails con el rol (ROLE_ADMIN o ROLE_USER)
        return org.springframework.security.core.userdetails.User
                .withUsername(usuario.getCorreo())
                .password(usuario.getContrasena())
                .authorities(rol)
                .build();
    }
}
