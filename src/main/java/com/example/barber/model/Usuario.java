package com.example.barber.model;

import jakarta.persistence.*;
import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "usuario")
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Usado como usuario/email de login
    @Column(nullable = false, unique = true, length = 150)
    private String correo;

    // Contraseña encriptada con BCrypt
    @Column(nullable = false, length = 200)
    private String contrasena;

    // Rol del usuario: "ROLE_ADMIN" o "ROLE_USER"
    @Column(nullable = false, length = 50)
    private String rol;
}
