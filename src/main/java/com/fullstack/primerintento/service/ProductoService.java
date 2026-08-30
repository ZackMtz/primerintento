package com.fullstack.primerintento.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.fullstack.primerintento.exception.RecursoDuplicadoException;
import com.fullstack.primerintento.exception.RecursoNoEncontradoException;
import com.fullstack.primerintento.dto.ProductoRequest;
import com.fullstack.primerintento.dto.ProductoResponse;
import com.fullstack.primerintento.entity.Categoria;
import com.fullstack.primerintento.entity.Producto;
import com.fullstack.primerintento.mapper.ProductoMapper;
import com.fullstack.primerintento.repository.ProductoRepository;

@Service
public class ProductoService {
    private final ProductoRepository repo;
    private final ProductoMapper mapper;

    public ProductoService(ProductoRepository repo, ProductoMapper mapper) {
        this.repo = repo;
        this.mapper = mapper;
    }

    @Transactional(readOnly = true)
    public List<ProductoResponse> listar() {
        return repo.findByActivoTrue()
            .stream()
            .map(mapper::aResponse)
            .toList();
    }

    @Transactional(readOnly = true)
    public ProductoResponse buscarPorId(Long id) {
        Producto producto = buscarEntidadPorId(id);
        return mapper.aResponse(producto);
    }

    private Producto buscarEntidadPorId(Long id) {
    return repo.findById(id)
            .orElseThrow(() -> new RecursoNoEncontradoException("Producto no encontrado: " + id));
    }

    @Transactional(readOnly = true)
    public List<ProductoResponse> buscarPorNombre(String texto) {
        return repo.findByNombreContainingIgnoreCaseAndActivoTrue(texto)
            .stream()
            .map(mapper::aResponse)
            .toList();
    }

    @Transactional(readOnly = true)
    public List<ProductoResponse> filtrarPorCategoria(Categoria categoria) {
        return repo.findByCategoriaAndActivoTrue(categoria)
            .stream()
            .map(mapper::aResponse)
            .toList();
    }

    @Transactional
    public ProductoResponse crear(ProductoRequest request){
        if (repo.existsByNombreIgnoreCase(request.nombre())){
            throw new RecursoDuplicadoException("Ya existe un producto con ese nombre");
        }
        Producto nuevo = mapper.aEntidad(request);
        nuevo.setActivo(true);
        Producto guardado = repo.save(nuevo);
        return mapper.aResponse(guardado);
    }

    @Transactional
    public ProductoResponse actualizar(Long id, ProductoRequest request) {
        Producto existente = buscarEntidadPorId(id);
        existente.setNombre(request.nombre());
        existente.setDescripcion(request.descripcion());
        existente.setPrecio(request.precio());
        existente.setStock(request.stock());
        existente.setCategoria(request.categoria());
        Producto actualizado = repo.save(existente);
        return mapper.aResponse(actualizado);
    }

    @Transactional
    public void eliminar(Long id) {
        Producto existente = buscarEntidadPorId(id);
        existente.setActivo(false);
        repo.save(existente);
    }
}
