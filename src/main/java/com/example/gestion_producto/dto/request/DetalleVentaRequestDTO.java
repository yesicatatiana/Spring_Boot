package com.example.gestion_producto.dto.request;

public record DetalleVentaRequestDTO(


        Long productoId,
        Long ventaId,
        Integer cantidad

) {}
