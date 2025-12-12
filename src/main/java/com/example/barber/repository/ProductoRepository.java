package com.example.barber.repository; // ¡Ajustado a tu paquete!

import com.example.barber.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;

// <Entidad que maneja, Tipo de la clave primaria>
public interface ProductoRepository extends JpaRepository<Producto, Long> {
}
