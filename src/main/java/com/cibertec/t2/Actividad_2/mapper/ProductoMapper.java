package com.cibertec.t2.Actividad_2.mapper;

import org.springframework.stereotype.Component;

import com.cibertec.t2.Actividad_2.dto.ProductoDTO;
import com.cibertec.t2.Actividad_2.entity.Producto;

@Component
public class ProductoMapper {

    public Producto toEntity(ProductoDTO dto) {
        Producto p = new Producto();
        p.setNombre(dto.getNombre());
        p.setPrecio(dto.getPrecio());
        p.setStock(dto.getStock());
        return p;
    }

    public ProductoDTO toDTO(Producto p) {
        ProductoDTO dto = new ProductoDTO();
        dto.setNombre(p.getNombre());
        dto.setPrecio(p.getPrecio());
        dto.setStock(p.getStock());
        return dto;
    }
}
