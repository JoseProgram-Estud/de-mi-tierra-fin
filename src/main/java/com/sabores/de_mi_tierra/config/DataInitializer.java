package com.sabores.de_mi_tierra.config;

import com.sabores.de_mi_tierra.entity.Rol;
import com.sabores.de_mi_tierra.entity.TipoUsuario;
import com.sabores.de_mi_tierra.entity.Usuario;
import com.sabores.de_mi_tierra.repository.RolRepository;
import com.sabores.de_mi_tierra.repository.UsuarioRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Optional;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initData(RolRepository rolRepository, UsuarioRepository usuarioRepository) {
        return args -> {
            // Asegurar que existan los roles básicos
            Rol rolCliente = crearRolSiNoExiste(rolRepository, "CLIENTE");
            Rol rolTrabajador = crearRolSiNoExiste(rolRepository, "TRABAJADOR");
            Rol rolAdmin = crearRolSiNoExiste(rolRepository, "ADMIN");

            // Crear usuario administrador por defecto si no existe
            if (!usuarioRepository.findByCorreo("admin@sabores.com").isPresent()) {
                Usuario admin = new Usuario();
                admin.setNombre("Administrador Principal");
                admin.setCorreo("admin@sabores.com");
                admin.setPassword("admin123");
                admin.setRol(rolAdmin);
                admin.setTipoUsuario(TipoUsuario.PERSONA);
                usuarioRepository.save(admin);
                System.out.println("Usuario administrador creado por defecto (admin@sabores.com / admin123)");
            }

            // Crear usuario trabajador por defecto si no existe
            if (!usuarioRepository.findByCorreo("trabajador@sabores.com").isPresent()) {
                Usuario trabajador = new Usuario();
                trabajador.setNombre("Trabajador Estrella");
                trabajador.setCorreo("trabajador@sabores.com");
                trabajador.setPassword("trabajador123");
                trabajador.setRol(rolTrabajador);
                trabajador.setTipoUsuario(TipoUsuario.PERSONA);
                usuarioRepository.save(trabajador);
                System.out.println("Usuario trabajador creado por defecto (trabajador@sabores.com / trabajador123)");
            }
        };
    }

    private Rol crearRolSiNoExiste(RolRepository repository, String nombre) {
        Optional<Rol> rolOpt = repository.findByNombre(nombre);
        if (rolOpt.isPresent()) {
            return rolOpt.get();
        }
        Rol nuevoRol = new Rol();
        nuevoRol.setNombre(nombre);
        return repository.save(nuevoRol);
    }
}
