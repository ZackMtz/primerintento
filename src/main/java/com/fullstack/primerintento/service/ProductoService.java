package com.fullstack.primerintento.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.fullstack.primerintento.entity.Categoria;
import com.fullstack.primerintento.entity.Producto;
import com.fullstack.primerintento.repository.ProductoRepository;

@Service
public class ProductoService {
    private final ProductoRepository repo;

    public ProductoService(ProductoRepository repo) {
        this.repo = repo;
    }

    @Transactional(readOnly = true)
    public List<Producto> Listar() {
        return repo.findByActivoTrue();
    }

    @Transactional(readOnly = true)
    public Producto buscarPorId(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado: " + id));
    }

    @Transactional(readOnly = true)
    public List<Producto> buscarPorNombre(String texto) {
        return repo.findByNombreContainingIgnoreCaseAndActivoTrue(texto);
    }

    @Transactional(readOnly = true)
    public List<Producto> filtrarPorCategoria(Categoria categoria) {
        return repo.findByCategoriaAndActivoTrue(categoria);
    }

    @Transactional
    public Producto crear(Producto producto){
        if (repo.existsByNombreIgnoreCase(producto.getNombre())){
            throw new RuntimeException("Ya existe un producto conese nombre");
        }
        producto.setId(null);
        producto.setActivo(true);
        return repo.save(producto);
    }

    @Transactional
    public Producto actualizar(Long id, Producto datos) {
        Producto existente = buscarPorId(id);
        existente.setNombre(datos.getNombre());
        existente.setDescripcion(datos.getDescripcion());
        existente.setPrecio(datos.getPrecio());
        existente.setStock(datos.getStock());
        existente.setCategoria(datos.getCategoria());
        return repo.save(existente);
    }

    @Transactional
    public void eliminar(Long id) {
        Producto existente = buscarPorId(id);
        existente.setActivo(false);
        repo.save(existente);
    }
}
