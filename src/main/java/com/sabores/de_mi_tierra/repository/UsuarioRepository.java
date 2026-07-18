package com.sabores.de_mi_tierra.repository;

import com.sabores.de_mi_tierra.entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    Usuario findByCorreoAndPassword(String correo, String password);
    Optional<Usuario> findByCorreo(String correo);
}
