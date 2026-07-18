package com.sabores.de_mi_tierra.controller;

import com.sabores.de_mi_tierra.entity.Usuario;
import com.sabores.de_mi_tierra.entity.Reserva;
import com.sabores.de_mi_tierra.service.UsuarioService;
import com.sabores.de_mi_tierra.service.ReporteService;
import com.sabores.de_mi_tierra.service.ReservaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin")
@CrossOrigin("*")
public class AdminController {

    @Autowired
    private UsuarioService usuarioService;

    @Autowired
    private ReporteService reporteService;
    
    @Autowired
    private ReservaService reservaService;

    @GetMapping("/usuarios")
    public List<Usuario> listarUsuarios() {
        return usuarioService.listarUsuarios();
    }

    @DeleteMapping("/usuarios/{id}")
    public void eliminarUsuario(@PathVariable Long id) {
        usuarioService.eliminarUsuario(id);
    }

    @GetMapping("/reservas")
    public List<Reserva> listarTodasLasReservas() {
        return reservaService.listarReservas();
    }

    // Un endpoint rápido para cambiar el rol del usuario (por ejemplo, asignar TRABAJADOR o ADMIN)
    @PutMapping("/usuarios/{id}/rol/{rolId}")
    public Usuario cambiarRol(@PathVariable Long id, @PathVariable Long rolId) {
        // Obtenemos el usuario y le cambiamos el rol.
        // Asumiendo que Rol y Usuario están relacionados.
        Usuario usuario = usuarioService.obtenerUsuario(id);
        if(usuario != null) {
            com.sabores.de_mi_tierra.entity.Rol nuevoRol = new com.sabores.de_mi_tierra.entity.Rol();
            nuevoRol.setId(rolId);
            usuario.setRol(nuevoRol);
            return usuarioService.guardarUsuario(usuario);
        }
        return null;
    }

    @GetMapping("/reporte/pdf")
    public ResponseEntity<byte[]> descargarReportePdf() {
        byte[] pdfBytes = reporteService.exportarReportePdf();

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_PDF);
        headers.setContentDispositionFormData("attachment", "reporte_reservas.pdf");

        return ResponseEntity.ok()
                .headers(headers)
                .body(pdfBytes);
    }
}
