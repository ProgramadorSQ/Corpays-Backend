package com.corpays.tienda.controller;

import com.corpays.tienda.dto.CheckoutRequest;
import com.corpays.tienda.dto.CheckoutResponse;
import com.corpays.tienda.service.TiendaService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/pedidos")
public class PedidoController {

    private final TiendaService tiendaService;

    public PedidoController(TiendaService tiendaService) {
        this.tiendaService = tiendaService;
    }

    @PostMapping("/checkout")
    public ResponseEntity<CheckoutResponse> checkout(@Valid @RequestBody CheckoutRequest request) {
        return ResponseEntity.ok(tiendaService.procesarCheckout(request));
    }

    @GetMapping("/{codigo}")
    public ResponseEntity<CheckoutResponse> obtenerPedido(@PathVariable String codigo) {
        CheckoutResponse pedido = tiendaService.consultarPedido(codigo);
        return pedido != null ? ResponseEntity.ok(pedido) : ResponseEntity.notFound().build();
    }
}
