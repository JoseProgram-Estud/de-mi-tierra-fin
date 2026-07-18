package com.sabores.de_mi_tierra.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data

public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;

    private String correo;

    private String password;

    @ManyToOne
    @JoinColumn(name = "rol_id")
    private Rol rol;

    @Enumerated(EnumType.STRING)
    private TipoUsuario tipoUsuario = TipoUsuario.PERSONA;

    // Campos para EMPRESA
    private String ruc;
    private String razonSocial;

}






