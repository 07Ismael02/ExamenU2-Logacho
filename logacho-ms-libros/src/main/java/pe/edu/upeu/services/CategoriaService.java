package pe.edu.upeu.services;

import pe.edu.upeu.entity.Categoria;
import java.util.List;

public interface CategoriaService {
    Categoria create(Categoria categoria);
    Categoria update(Long id, Categoria categoria);
    void delete(Long id);
    Categoria findById(Long id);
    List<Categoria> findAll();
}
