package ni.edu.uam.MenuCafeteria.service;

import ni.edu.uam.MenuCafeteria.models.Categoria;
import ni.edu.uam.MenuCafeteria.repository.CategoriaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoriaServicio {

    private final CategoriaRepository categoriaRepository;

    public CategoriaServicio(CategoriaRepository categoriaRepository) {
        this.categoriaRepository = categoriaRepository;
    }

    public List<Categoria> findAll() {
        return categoriaRepository.findAll();
    }

    public Categoria findById(Long id) {
        return categoriaRepository.findById(id).orElse(null);
    }

    public Categoria save(Categoria categoria) {
        return categoriaRepository.save(categoria);
    }

    public Categoria update(Long id, Categoria categoria) {
        Categoria categoriaExistente = findById(id);

        if (categoriaExistente == null) {
            return null;
        }

        categoriaExistente.setNombre(categoria.getNombre());
        categoriaExistente.setDescripcion(categoria.getDescripcion());

        return categoriaRepository.save(categoriaExistente);
    }

    public boolean deleteById(Long id) {
        Categoria categoriaExistente = findById(id);

        if (categoriaExistente == null) {
            return false;
        }

        categoriaRepository.deleteById(id);
        return true;
    }
}