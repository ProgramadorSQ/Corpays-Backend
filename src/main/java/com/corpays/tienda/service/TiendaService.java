package com.corpays.tienda.service;

import com.corpays.tienda.dto.CheckoutRequest;
import com.corpays.tienda.dto.CheckoutResponse;
import com.corpays.tienda.model.Mueble;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class TiendaService {

    private final List<Mueble> catalogo = List.of(
        new Mueble(
            "toc-80-led",
            "Tocador Melamina 80 cm con Espejo y LED",
            "Tocadores",
            "80 cm x 40 cm x 150 cm (18 mm)",
            540.00,
            "https://images.unsplash.com/photo-1505693416388-ac5ce068fe85?auto=format&fit=crop&w=800&q=80",
            List.of("Blanco Frost", "Roble Santa Fe", "Nogal Amazonas"),
            "Fabricado en melamina de 18 mm con cajones de corredera telescópica e iluminación LED cálida."
        ),
        new Mueble(
            "rop-espejo-led",
            "Ropero Melamina con Puerta Espejo y Luz LED",
            "Roperos y Closets",
            "120 cm x 55 cm x 200 cm (18 mm)",
            1280.00,
            "https://images.unsplash.com/photo-1555041469-a586c61ea9bc?auto=format&fit=crop&w=800&q=80",
            List.of("Blanco Frost", "Humo / Blanco", "Roble Claro"),
            "Amplio espacio de colgado, maletera superior, puerta espejo de cuerpo entero y tira LED integrada."
        ),
        new Mueble(
            "zap-18mm",
            "Zapatera Organizadora Alta en Melamina",
            "Zapateras",
            "75 cm x 35 cm x 120 cm (18 mm)",
            360.00,
            "https://images.unsplash.com/photo-1586023492125-27b2c045efd7?auto=format&fit=crop&w=800&q=80",
            List.of("Roble Santa Fe", "Blanco Frost", "Gris Grafito"),
            "Compartimentos ventilados y repisas regulables en melamina de 18 mm con tapacanto grueso."
        ),
        new Mueble(
            "tv-centro-180",
            "Centro de Entretenimiento TV hasta 65\"",
            "Centros TV",
            "180 cm x 38 cm x 45 cm (18 mm)",
            690.00,
            "https://images.unsplash.com/photo-1595428774223-ef52624120d2?auto=format&fit=crop&w=800&q=80",
            List.of("Nogal Amazonas", "Blanco Frost", "Roble Oscuro"),
            "Diseño suspendido o con base reforzada, pasacables oculto y gavetas con cierre suave."
        )
    );

    private final Map<String, CheckoutResponse> pedidosGuardados = new ConcurrentHashMap<>();

    public List<Mueble> listarMuebles(String categoria) {
        if (categoria == null || categoria.isBlank() || categoria.equalsIgnoreCase("Todos")) {
            return catalogo;
        }
        return catalogo.stream()
            .filter(m -> m.categoria().equalsIgnoreCase(categoria))
            .toList();
    }

    public CheckoutResponse procesarCheckout(CheckoutRequest req) {
        double subtotal = req.items().stream()
            .mapToDouble(i -> i.precioUnitario() * i.cantidad())
            .sum();

        double envio = subtotal >= 800.0 ? 0.0 : 45.0;
        double total = subtotal + envio;

        String codigo = "CRP-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        String estado = switch (req.metodoPago().toUpperCase()) {
            case "TARJETA", "YAPE_PLIN" -> "PAGADO_CONFIRMADO";
            case "TRANSFERENCIA" -> "PENDIENTE_VERIFICACION_PAGO";
            default -> "CONFIRMADO_CONTRAENTREGA";
        };

        String instruccion = switch (req.metodoPago().toUpperCase()) {
            case "TARJETA" -> "Pago procesado con tarjeta terminada en " +
                (req.ultimos4Tarjeta() != null && !req.ultimos4Tarjeta().isBlank() ? req.ultimos4Tarjeta() : "****") +
                ". Recibirás tu comprobante en " + req.clienteEmail() + ".";
            case "YAPE_PLIN" -> "Pago registrado vía Yape/Plin para entrega en " + req.distritoEntrega() + ".";
            case "TRANSFERENCIA" -> "Realiza la transferencia a cuenta corporativa CORPAYS y envía el voucher por correo o WhatsApp.";
            default -> "Coordinaremos la entrega y el pago al recibir tu mueble en " + req.distritoEntrega() + ".";
        };

        CheckoutResponse resp = new CheckoutResponse(
            codigo, estado, req.metodoPago().toUpperCase(),
            subtotal, envio, total, Instant.now(), instruccion
        );
        pedidosGuardados.put(codigo, resp);
        return resp;
    }

    public CheckoutResponse consultarPedido(String codigo) {
        return pedidosGuardados.get(codigo);
    }
}
