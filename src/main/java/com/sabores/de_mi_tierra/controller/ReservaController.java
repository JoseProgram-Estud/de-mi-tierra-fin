package com.sabores.de_mi_tierra.controller;

import com.sabores.de_mi_tierra.entity.Reserva;
import com.sabores.de_mi_tierra.entity.TipoUsuario;
import com.sabores.de_mi_tierra.entity.Usuario;
import com.sabores.de_mi_tierra.dto.ReservaDTO;
import com.sabores.de_mi_tierra.repository.UsuarioRepository;
import com.sabores.de_mi_tierra.service.ReservaService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/reservas")
@CrossOrigin("*")
public class ReservaController {

    @Autowired
    private ReservaService reservaService;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @GetMapping
    public List<Reserva> listarReservas() {
        return reservaService.listarReservas();
    }

    @PostMapping
    public ResponseEntity<?> guardarReserva(@Valid @RequestBody ReservaDTO reservaDTO) {

        int personas = reservaDTO.getPersonas();

        // Buscar usuario para verificar su tipo
        Usuario usuarioDB = usuarioRepository.findById(reservaDTO.getUsuario().getId()).orElse(null);

        if (usuarioDB == null) {
            return ResponseEntity.badRequest().body("Usuario no encontrado.");
        }

        TipoUsuario tipo = usuarioDB.getTipoUsuario();

        if (tipo == TipoUsuario.EMPRESA) {
            // Empresa: mínimo 50, máximo 1000
            if (personas < 50 || personas > 1000) {
                return ResponseEntity.badRequest()
                        .body("Las empresas deben reservar entre 50 y 1000 personas.");
            }
        } else {
            // Persona normal: mínimo 1, máximo 50
            if (personas < 1 || personas > 50) {
                return ResponseEntity.badRequest()
                        .body("Las reservas personales son para un máximo de 50 personas.");
            }
        }

        Reserva reserva = new Reserva();
        reserva.setFecha(reservaDTO.getFecha());
        reserva.setHora(reservaDTO.getHora());
        reserva.setPersonas(personas);
        reserva.setNotas(reservaDTO.getNotas());

        Usuario usuario = new Usuario();
        usuario.setId(reservaDTO.getUsuario().getId());
        reserva.setUsuario(usuario);

        return ResponseEntity.ok(reservaService.guardarReserva(reserva));
    }

    @PutMapping("/{id}/estado")
    public Reserva actualizarEstado(@PathVariable Long id, @RequestParam String estado, @RequestParam(required = false) Long trabajadorId) {
        return reservaService.actualizarEstado(id, estado, trabajadorId);
    }
}