package com.example.barber.controller;

import com.example.barber.model.Producto;
import com.example.barber.service.ProductoService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/productos")
@Api(value = "Sistema de Gestión de Productos")
public class ProductoController {

    @Autowired
    private ProductoService productoService;

    // GET: /api/productos
    @GetMapping
    @ApiOperation(value = "Ver una lista de productos disponibles", response = List.class)
    public List<Producto> getAllProductos() {
        return productoService.getAllProductos();
    }

    // GET: /api/productos/{id}
    @GetMapping("/{id}")
    @ApiOperation(value = "Obtener un producto por Id")
    public Producto getProductoById(@PathVariable Long id) {
        // ⭐⭐ AQUÍ ESTÁ LA CORRECCIÓN ⭐⭐
        return productoService.getProductoById(id);
    }

    // POST: /api/productos
    @PostMapping
    @ApiOperation(value = "Añadir un nuevo producto")
    public Producto createProducto(@RequestBody Producto producto) {
        return productoService.saveProducto(producto);
    }

    // PUT: /api/productos/{id}
    @PutMapping("/{id}")
    @ApiOperation(value = "Actualizar un producto existente")
    public Producto updateProducto(@PathVariable Long id, @RequestBody Producto producto) {
        // ⭐⭐ AQUÍ ESTÁ LA CORRECCIÓN ⭐⭐
        Producto existingProducto = productoService.getProductoById(id);
        if (existingProducto != null) {
            existingProducto.setNombre(producto.getNombre());
            existingProducto.setPrecio(producto.getPrecio());
            return productoService.saveProducto(existingProducto);
        }
        return null;
    }

    // DELETE: /api/productos/{id}
    @DeleteMapping("/{id}")
    @ApiOperation(value = "Eliminar un producto")
    public void deleteProducto(@PathVariable Long id) {
        productoService.deleteProducto(id);
    }
}