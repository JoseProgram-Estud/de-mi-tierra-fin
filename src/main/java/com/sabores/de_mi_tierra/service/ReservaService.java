package com.sabores.de_mi_tierra.service;


import com.sabores.de_mi_tierra.entity.Reserva;
import com.sabores.de_mi_tierra.entity.Usuario;
import com.sabores.de_mi_tierra.repository.ReservaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReservaService {

    @Autowired
    private ReservaRepository reservaRepository;

    public List<Reserva> listarReservas() {
        return reservaRepository.findAll();
    }

    public Reserva guardarReserva(Reserva reserva) {
        return reservaRepository.save(reserva);
    }

    public Reserva actualizarEstado(Long id, String estado, Long trabajadorId) {
        Reserva reserva = reservaRepository.findById(id).orElse(null);
        if (reserva != null) {
            reserva.setEstado(estado);
            if (trabajadorId != null) {
                Usuario trabajador = new Usuario();
                trabajador.setId(trabajadorId);
                reserva.setTrabajador(trabajador);
            }
            return reservaRepository.save(reserva);
        }
        return null;
    }
}