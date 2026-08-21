package com.fullstack.primerintento.mapper;

import org.springframework.stereotype.Component;

import com.fullstack.primerintento.dto.ProductoRequest;
import com.fullstack.primerintento.dto.ProductoResponse;
import com.fullstack.primerintento.entity.Producto;

@Component
public class ProductoMapper {
    
    public Producto aEntidad(ProductoRequest request){
        Producto producto = new Producto();
        producto.setNombre(request.nombre());
        producto.setDescripcion(request.descripcion());
        producto.setPrecio(request.precio());
        producto.setStock(request.stock());
        producto.setCategoria(request.categoria());
        return producto;
    }

    public ProductoResponse aResponse(Producto producto){
        return new ProductoResponse(
            producto.getId(),
            producto.getNombre(),
            producto.getDescripcion(),
            producto.getPrecio(),
            producto.getStock(),
            producto.getCategoria(),
            producto.getFechaCreacion()
        );
    }
}
