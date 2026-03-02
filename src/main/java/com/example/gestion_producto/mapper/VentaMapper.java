package com.example.gestion_producto.mapper;

import com.example.gestion_producto.dto.response.VentaResponseDTO;
import com.example.gestion_producto.model.Venta;

public class VentaMapper {
    public VentaResponseDTO entidadADTO(Venta venta){
        if (venta == null) return  null;
        return  new VentaResponseDTO(
                venta.getId(),
                venta.getFecha(),
                venta.getTotal()
        );
    }
}
