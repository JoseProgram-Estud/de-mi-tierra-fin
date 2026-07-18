package com.sabores.de_mi_tierra.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class ReservaDTO {

    private Long id;

    @NotBlank(message = "La fecha de la reserva es obligatoria")
    private String fecha;

    @NotBlank(message = "La hora de la reserva es obligatoria")
    private String hora;

    @NotNull(message = "Debe indicar la cantidad de personas")
    @Min(value = 1, message = "La reserva debe ser para al menos 1 persona")
    private Integer personas;

    private String notas;

    @Valid
    @NotNull(message = "Los datos del usuario son requeridos para la reserva")
    private UsuarioRefDTO usuario;

    private String estado;
}
