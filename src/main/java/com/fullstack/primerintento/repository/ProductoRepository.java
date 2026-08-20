package com.fullstack.primerintento.repository;


import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import com.fullstack.primerintento.entity.Categoria;
import com.fullstack.primerintento.entity.Producto;

public interface ProductoRepository extends JpaRepository<Producto, Long>{
    
    List<Producto> findByActivoTrue();
    List<Producto> findByCategoriaAndActivoTrue(Categoria categoria);
    List<Producto> findByNombreContainingIgnoreCaseAndActivoTrue(String nombre);

    boolean existsByNombreIgnoreCase(String nombre);
}
