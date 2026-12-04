package com.corpays.tienda.model;

import java.util.List;

public record Mueble(
    String id,
    String nombre,
    String categoria,
    String dimensiones,
    double precio,
    String imagenUrl,
    List<String> colores,
    String descripcion
) {}
