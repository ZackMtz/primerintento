package com.fullstack.primerintento.config;

import java.math.BigDecimal;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import com.fullstack.primerintento.entity.Categoria;
import com.fullstack.primerintento.entity.Producto;
import com.fullstack.primerintento.repository.ProductoRepository;

@Component
public class CargaInicial implements CommandLineRunner {
    private final ProductoRepository repo;

    public CargaInicial(ProductoRepository repo) {
        this.repo = repo;
    }

    @Override
    public void run(String... args){
        if (repo.count() > 0){
            return;
        }
    

        repo.save(crear("Portatil 14 pulgadas", "8 GB RAM, 512 GB SSD",
                    "3200000.00", 12, Categoria.ELECTRONICA));
        repo.save(crear("Camiseta algodon", "Talla M, color negro",
                    "59900.00", 40, Categoria.ROPA));
        repo.save(crear("Cafe molido 500g", "Tostion media",
                    "28500.00", 75, Categoria.ALIMENTACION));

    System.out.println(">>> Productos Cargados: " + repo.count());
    }
    
    private Producto crear(String nombre, String descripcion, String precio, int stock, Categoria categoria) {
        Producto p = new Producto();
        p.setNombre(nombre);
        p.setDescripcion(descripcion);
        p.setPrecio(new BigDecimal(precio));
        p.setStock(stock);
        p.setCategoria(categoria);
        p.setActivo(true);
        return p;
    
    }
}
