package com.sabores.de_mi_tierra.controller;

import com.sabores.de_mi_tierra.entity.Usuario;
import com.sabores.de_mi_tierra.entity.TipoUsuario;
import com.sabores.de_mi_tierra.dto.UsuarioDTO;
import com.sabores.de_mi_tierra.service.UsuarioService;
import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/usuarios")

public class UsuarioController {

    @Autowired
    private UsuarioService usuarioService;

    // LISTAR
    @GetMapping
    public List<Usuario> listarUsuarios() {
        return usuarioService.listarUsuarios();
    }

    // GUARDAR
    @PostMapping
    public Usuario guardarUsuario(@Valid @RequestBody UsuarioDTO usuarioDTO) {
        Usuario usuario = new Usuario();
        usuario.setNombre(usuarioDTO.getNombre());
        usuario.setCorreo(usuarioDTO.getCorreo());
        usuario.setPassword(usuarioDTO.getPassword());
        
        if (usuarioDTO.getTipoUsuario() != null && usuarioDTO.getTipoUsuario().equalsIgnoreCase("EMPRESA")) {
            usuario.setTipoUsuario(TipoUsuario.EMPRESA);
            usuario.setRuc(usuarioDTO.getRuc());
            usuario.setRazonSocial(usuarioDTO.getRazonSocial());
        } else {
            usuario.setTipoUsuario(TipoUsuario.PERSONA);
        }
        
        // El rol podría asignarse aquí o en el servicio
        return usuarioService.guardarUsuario(usuario);
    }

    // ELIMINAR
    @DeleteMapping("/{id}")
    public void eliminarUsuario(@PathVariable Long id) {
        usuarioService.eliminarUsuario(id);
    }


    @GetMapping("/{id}")
    public Usuario obtenerUsuario(@PathVariable Long id) {
        return usuarioService.obtenerUsuario(id);
    }


    @PutMapping("/{id}")
    public Usuario actualizarUsuario(
            @PathVariable Long id,
            @Valid @RequestBody UsuarioDTO usuarioDTO) {

        Usuario usuario = new Usuario();
        usuario.setNombre(usuarioDTO.getNombre());
        usuario.setCorreo(usuarioDTO.getCorreo());
        usuario.setPassword(usuarioDTO.getPassword());
        
        if (usuarioDTO.getTipoUsuario() != null && usuarioDTO.getTipoUsuario().equalsIgnoreCase("EMPRESA")) {
            usuario.setTipoUsuario(TipoUsuario.EMPRESA);
            usuario.setRuc(usuarioDTO.getRuc());
            usuario.setRazonSocial(usuarioDTO.getRazonSocial());
        } else {
            usuario.setTipoUsuario(TipoUsuario.PERSONA);
        }

        return usuarioService.actualizarUsuario(id, usuario);
    }

    @PostMapping("/login")
    public Usuario login(@RequestBody Usuario usuario) {

        return usuarioService.login(
                usuario.getCorreo(),
                usuario.getPassword()
        );
    }

}