package com.corpays.tienda.dto;

import com.corpays.tienda.model.ItemCarrito;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

public record CheckoutRequest(
    @NotBlank String clienteNombre,
    @Email @NotBlank String clienteEmail,
    @NotBlank String clienteTelefono,
    @NotBlank String distritoEntrega,
    @NotBlank String metodoPago,
    String ultimos4Tarjeta,
    @NotEmpty List<ItemCarrito> items
) {}
