package com.example.gestion_producto.dto.response;


import java.math.BigDecimal;
import java.time.LocalDateTime;

public record VentaResponseDTO(
        LocalDateTime fecha,
        BigDecimal total
) {}



//List<DetalleVentaResponseDTO> detalles
