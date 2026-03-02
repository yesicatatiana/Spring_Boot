package com.example.gestion_producto.dto.request;


import java.math.BigDecimal;

public record ProductoRequestDTO(
        String nombre,
        BigDecimal precio,
        Integer stock
) {}