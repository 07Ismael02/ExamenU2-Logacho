package pe.edu.upeu.services;

import pe.edu.upeu.entity.Autor;
import java.util.List;

public interface AutorService {
    Autor create(Autor autor);
    Autor update(Long id, Autor autor);
    void delete(Long id);
    Autor findById(Long id);
    List<Autor> findAll();
}
