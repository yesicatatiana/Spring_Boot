package com.example.gestion_producto.dto.response;

import java.math.BigDecimal;

public record DetalleVentaResponseDTO(
        Long id,
        Integer cantidad,
        ProductoResponseDTO producto,
        VentaResponseDTO venta
) {}