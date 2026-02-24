package com.example.gestion_producto.dto.request;


import jakarta.validation.constraints.NotEmpty;
import java.util.List;

public record VentaRequestDTO(

        @NotEmpty
        List<DetalleVentaRequestDTO> detalles
) {}