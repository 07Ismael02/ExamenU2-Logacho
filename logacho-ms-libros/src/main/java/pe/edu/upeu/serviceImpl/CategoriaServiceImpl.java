package pe.edu.upeu.serviceImpl;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import pe.edu.upeu.entity.Categoria;
import pe.edu.upeu.errors.NotFoundException;
import pe.edu.upeu.repository.CategoriaRepository;
import pe.edu.upeu.services.CategoriaService;

import java.util.List;

@ApplicationScoped
public class CategoriaServiceImpl implements CategoriaService {

    @Inject
    CategoriaRepository repository;

    @Override
    @Transactional
    public Categoria create(Categoria categoria) {
        repository.persist(categoria);
        return categoria;
    }

    @Override
    @Transactional
    public Categoria update(Long id, Categoria categoria) {
        Categoria entity = findById(id);
        entity.nombre = categoria.nombre;
        entity.descripcion = categoria.descripcion;
        return entity;
    }

    @Override
    @Transactional
    public void delete(Long id) {
        if (!repository.deleteById(id)) {
            throw new NotFoundException("Categoria no encontrada con id: " + id);
        }
    }

    @Override
    public Categoria findById(Long id) {
        Categoria entity = repository.findById(id);
        if (entity == null) {
            throw new NotFoundException("Categoria no encontrada con id: " + id);
        }
        return entity;
    }

    @Override
    public List<Categoria> findAll() {
        return repository.listAll();
    }
}
