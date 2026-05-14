package ni.edu.uam.MenuCafeteria.repository;

import ni.edu.uam.MenuCafeteria.models.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CategoriaRepository extends JpaRepository<Categoria, Long> {
}