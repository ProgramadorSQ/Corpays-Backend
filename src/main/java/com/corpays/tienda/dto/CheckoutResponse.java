package com.corpays.tienda.dto;

import java.time.Instant;

public record CheckoutResponse(
    String codigoPedido,
    String estado,
    String metodoPago,
    double subtotal,
    double envio,
    double total,
    Instant fechaCreacion,
    String mensajeInstruccion
) {}
