package com.fullstack.primerintento.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.fullstack.primerintento.entity.Categoria;

public record ProductoResponse(
        Long id,
        String nombre,
        String descripcion,
        BigDecimal precio,
        Integer stock,
        Categoria categoria,
        LocalDateTime fechaCreacion
) {
}