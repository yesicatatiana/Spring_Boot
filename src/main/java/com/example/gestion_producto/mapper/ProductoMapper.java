package com.example.gestion_producto.mapper;

import com.example.gestion_producto.dto.request.ProductoRequestDTO;
import com.example.gestion_producto.dto.response.ProductoResponseDTO;
import com.example.gestion_producto.model.Producto;
import org.springframework.stereotype.Component;

@Component
public class ProductoMapper {
    public ProductoResponseDTO entidadADTO(Producto producto){
        if (producto == null) return null;
        return new ProductoResponseDTO(
                producto.getId(),
                producto.getNombre(),
                producto.getPrecio(),
                producto.getStock()
        );

    }

    public Producto DTOEntidad(ProductoRequestDTO dto) {
        if (dto == null) return  null;
        Producto p = new Producto();
        p.setNombre(dto.nombre());
        p.setPrecio(dto.precio());
        p.setStock(dto.stock());
        return  p;
    }

    public void actualizarEntidadDesdeDTO(Producto producto, ProductoResponseDTO dto){
        if (producto == null || dto == null) return;
        producto.setNombre(dto.nombre());
        producto.setPrecio(dto.precio());
        producto.setStock(dto.stock());
    }
}
