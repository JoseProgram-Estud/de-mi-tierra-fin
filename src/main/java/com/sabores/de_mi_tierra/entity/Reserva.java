package com.sabores.de_mi_tierra.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data

public class Reserva {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String fecha;

    private String hora;

    private int personas;

    private String notas;

    @ManyToOne
    @JoinColumn(name = "usuario_id")
    private Usuario usuario;

    private String estado = "Pendiente";

    @ManyToOne
    @JoinColumn(name = "trabajador_id")
    private Usuario trabajador;
}


