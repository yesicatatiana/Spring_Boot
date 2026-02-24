package com.example.gestion_producto.dto.request;

import jakarta.validation.constraints.*;

public record DetalleVentaRequestDTO(

        @NotNull
        Long productoId,

        @NotNull
        @Positive
        Integer cantidad
) {}