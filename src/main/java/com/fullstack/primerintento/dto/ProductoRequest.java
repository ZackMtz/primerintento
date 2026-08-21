package com.fullstack.primerintento.dto;

import java.math.BigDecimal;

import com.fullstack.primerintento.entity.Categoria;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;

public record ProductoRequest (
    
    @NotBlank(message = "El nombre es obligatorio")
    @Size(max = 120, message = "El nombre no puede superar 120 caracteres")
    String nombre,

    @Size(max = 500, message = "La decripcion no puede superar 500 caracteres")
    String descripcion,

    @NotNull(message = "El precio es obligaorio")
    @DecimalMin(value = "0.0", inclusive = false, message = "El precio debe ser mayor a 0")
    BigDecimal precio,

    @NotNull(message = "El stock es obligatorio")
    @PositiveOrZero(message = "El stock no puede ser negativo")
    Integer stock,

    @NotNull(message = "La categoria es obligatoria")
    Categoria categoria

) {
    
}
