package com.example.gestion_producto.mapper;

import com.example.gestion_producto.dto.request.DetalleVentaRequestDTO;
import com.example.gestion_producto.dto.response.DetalleVentaResponseDTO;
import com.example.gestion_producto.dto.response.ProductoResponseDTO;
import com.example.gestion_producto.dto.response.VentaResponseDTO;
import com.example.gestion_producto.model.DetalleVenta;
import com.example.gestion_producto.model.Producto;
import com.example.gestion_producto.model.Venta;

public class DetalleVentaMapper {
    public DetalleVentaResponseDTO entidadADTO(DetalleVenta dt, ProductoResponseDTO dtop, VentaResponseDTO dtov) {
        if (dt == null || dtop == null || dtov == null) return null;
        return new DetalleVentaResponseDTO(
                dt.getId(),
                dt.getCantidad(),
                dtop,
                dtov
        );
    }

    public DetalleVenta DTOAEntidad(DetalleVentaResponseDTO dto, Producto producto, Venta venta){
        if (dto == null || producto == null || venta == null) return null;
        DetalleVenta d = new DetalleVenta();
        d.setCantidad(dto.cantidad());
        d.setProducto(producto);
        d.setVenta(venta);
        return d;
    }

    public void  actualizarEntidadDesdeDTO(DetalleVenta detalleVenta, DetalleVentaRequestDTO dto, Producto producto, Venta venta){
        if (detalleVenta == null || dto == null) return;
        detalleVenta.setCantidad(dto.cantidad());
    }
}
