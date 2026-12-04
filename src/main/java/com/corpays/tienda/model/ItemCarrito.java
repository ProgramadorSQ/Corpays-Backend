package com.corpays.tienda.model;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public record ItemCarrito(
    @NotBlank String muebleId,
    @NotBlank String nombre,
    @NotBlank String colorSeleccionado,
    @Min(1) int cantidad,
    @Min(0) double precioUnitario
) {}
