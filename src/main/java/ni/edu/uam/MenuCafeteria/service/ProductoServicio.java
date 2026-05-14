package ni.edu.uam.MenuCafeteria.service;

import ni.edu.uam.MenuCafeteria.models.Categoria;
import ni.edu.uam.MenuCafeteria.models.Producto;
import ni.edu.uam.MenuCafeteria.repository.CategoriaRepository;
import ni.edu.uam.MenuCafeteria.repository.ProductoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductoServicio {

    private final ProductoRepository productoRepository;
    private final CategoriaRepository categoriaRepository;

    public ProductoServicio(
            ProductoRepository productoRepository,
            CategoriaRepository categoriaRepository
    ) {
        this.productoRepository = productoRepository;
        this.categoriaRepository = categoriaRepository;
    }

    public List<Producto> findAll() {
        return productoRepository.findAll();
    }

    public Producto findById(Long id) {
        return productoRepository.findById(id).orElse(null);
    }

    public List<Producto> findByCategoriaId(Long idCategoria) {
        return productoRepository.findByCategoriaId(idCategoria);
    }

    public Producto save(Producto producto) {
        if (producto.getCategoria() == null || producto.getCategoria().getId() == null) {
            return null;
        }

        Categoria categoria = categoriaRepository
                .findById(producto.getCategoria().getId())
                .orElse(null);

        if (categoria == null) {
            return null;
        }

        producto.setCategoria(categoria);

        return productoRepository.save(producto);
    }

    public Producto update(Long id, Producto producto) {
        Producto productoExistente = findById(id);

        if (productoExistente == null) {
            return null;
        }

        if (producto.getCategoria() == null || producto.getCategoria().getId() == null) {
            return null;
        }

        Categoria categoria = categoriaRepository
                .findById(producto.getCategoria().getId())
                .orElse(null);

        if (categoria == null) {
            return null;
        }

        productoExistente.setNombre(producto.getNombre());
        productoExistente.setDescripcion(producto.getDescripcion());
        productoExistente.setPrecio(producto.getPrecio());
        productoExistente.setDisponible(producto.getDisponible());
        productoExistente.setCategoria(categoria);

        return productoRepository.save(productoExistente);
    }

    public boolean deleteById(Long id) {
        Producto productoExistente = findById(id);

        if (productoExistente == null) {
            return false;
        }

        productoRepository.deleteById(id);
        return true;
    }
}