package com.example.gestion_producto.dto.request;

import jakarta.validation.constraints.*;

public record DetalleVentaRequestDTO(

        Long productoId,
        Long ventaId,
        Integer cantidad

) {}




