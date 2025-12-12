package com.example.barber.controller;

import com.example.barber.model.Usuario;
import com.example.barber.service.UsuarioService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/usuarios") // NUEVO ENDPOINT
@Api(value = "Sistema de Gestión de Usuarios")
public class UsuarioController {

    @Autowired
    private UsuarioService usuarioService;

    // GET: /api/usuarios
    /*@GetMapping
    @ApiOperation(value = "Ver una lista de usuarios registrados", response = List.class)
    public List<Usuario> getAllUsuarios() {
        return usuarioService.getAllUsuarios();
    }

    // GET: /api/usuarios/{id}
    @GetMapping("/{id}")
    @ApiOperation(value = "Obtener un usuario por Id")
    public Usuario getUsuarioById(@PathVariable Long id) {
        return usuarioService.getUsuarioById(id);
    }

    // POST: /api/usuarios
    @PostMapping
    @ApiOperation(value = "Registrar un nuevo usuario")
    public Usuario createUsuario(@RequestBody Usuario usuario) {
        return usuarioService.saveUsuario(usuario);
    }

    // PUT: /api/usuarios/{id}
    @PutMapping("/{id}")
    @ApiOperation(value = "Actualizar los datos de un usuario")
    public Usuario updateUsuario(@PathVariable Long id, @RequestBody Usuario usuario) {
        Usuario existingUsuario = usuarioService.getUsuarioById(id);
        if (existingUsuario != null) {
            existingUsuario.setCorreo(usuario.getCorreo());
            existingUsuario.setContrasena(usuario.getContrasena());
            return usuarioService.saveUsuario(existingUsuario);
        }
        return null;
    }

    // DELETE: /api/usuarios/{id}
    @DeleteMapping("/{id}")
    @ApiOperation(value = "Eliminar un usuario")
    public void deleteUsuario(@PathVariable Long id) {
        usuarioService.deleteUsuario(id);
    }*/
}