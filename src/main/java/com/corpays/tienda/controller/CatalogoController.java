package com.corpays.tienda.controller;

import com.corpays.tienda.model.Mueble;
import com.corpays.tienda.service.TiendaService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/muebles")
public class CatalogoController {

    private final TiendaService tiendaService;

    public CatalogoController(TiendaService tiendaService) {
        this.tiendaService = tiendaService;
    }

    @GetMapping
    public List<Mueble> getMuebles(@RequestParam(required = false) String categoria) {
        return tiendaService.listarMuebles(categoria);
    }
}
