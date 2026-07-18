package com.sabores.de_mi_tierra.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class UsuarioRefDTO {
    
    @NotNull(message = "El ID del usuario es requerido para asociar la reserva")
    private Long id;
}
