package com.example.barber.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Producto {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    // Nombre del producto (ej: "Shampoo Premium")
    @Column(nullable = false, length = 150)
    private String nombre;

    // Precio del producto (ej: 5000.0)
    @Column(nullable = false)
    private Double precio;

    // Descripción del producto (ej: "Limpieza profunda y cuidado del cuero cabelludo")
    @Column(length = 500)
    private String descripcion;

    // URL de la imagen del producto (ej: "https://midominio.com/img/shampoo.png")
    @Column(length = 500)
    private String imagenUrl;
}
