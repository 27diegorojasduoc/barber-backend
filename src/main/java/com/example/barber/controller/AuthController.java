package com.example.barber.controller;

import com.example.barber.security.jwt.JwtService;
import com.example.barber.service.UsuarioService;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")   // 👈 IMPORTANTE: ahora TODAS las rutas empiezan con /api/auth
public class AuthController {

    private final AuthenticationManager authManager;
    private final JwtService jwtService;
    private final UsuarioService usuarioService;

    public AuthController(AuthenticationManager authManager,
                          JwtService jwtService,
                          UsuarioService usuarioService) {
        this.authManager = authManager;
        this.jwtService = jwtService;
        this.usuarioService = usuarioService;
    }

    // ====== REGISTRO ======
    @PostMapping("/register")
    public Map<String, String> register(@RequestBody Map<String, String> body) {
        String correo = body.get("correo");
        String contrasena = body.get("contrasena");

        if (correo == null || contrasena == null ||
                correo.isBlank() || contrasena.isBlank()) {
            throw new IllegalArgumentException("correo y contraseña son requeridos");
        }

        usuarioService.register(correo, contrasena);

        return Map.of("message", "Usuario registrado correctamente");
    }

    // ====== LOGIN ======
    @PostMapping("/login")
    public Map<String, Object> login(@RequestBody Map<String, String> body) {
        String correo = body.get("correo");
        String contrasena = body.get("contrasena");

        Authentication auth = authManager.authenticate(
                new UsernamePasswordAuthenticationToken(correo, contrasena)
        );

        if (!auth.isAuthenticated()) {
            throw new RuntimeException("Credenciales inválidas");
        }

        String token = jwtService.generateToken(correo);

        String rol = auth.getAuthorities().stream()
                .findFirst()
                .map(GrantedAuthority::getAuthority)
                .orElse("ROLE_USER");

        return Map.of(
                "token", token,
                "rol", rol,
                "correo", correo
        );
    }
}
