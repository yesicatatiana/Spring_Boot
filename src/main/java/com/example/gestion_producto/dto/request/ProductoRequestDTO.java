package com.example.gestion_producto.dto.request;

import jakarta.validation.constraints.*;
        import java.math.BigDecimal;

public record ProductoRequestDTO(

        @NotBlank
        String nombre,

        @NotNull
        @Positive
        BigDecimal precio,

        @NotNull
        @Min(0)
        Integer stock
) {}