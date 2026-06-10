package pe.edu.upeu.serviceImpl;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import pe.edu.upeu.entity.Autor;
import pe.edu.upeu.errors.NotFoundException;
import pe.edu.upeu.repository.AutorRepository;
import pe.edu.upeu.services.AutorService;

import java.util.List;

@ApplicationScoped
public class AutorServiceImpl implements AutorService {

    @Inject
    AutorRepository repository;

    @Override
    @Transactional
    public Autor create(Autor autor) {
        repository.persist(autor);
        return autor;
    }

    @Override
    @Transactional
    public Autor update(Long id, Autor autor) {
        Autor entity = findById(id);
        entity.nombres = autor.nombres;
        entity.apellidos = autor.apellidos;
        entity.nacionalidad = autor.nacionalidad;
        return entity;
    }

    @Override
    @Transactional
    public void delete(Long id) {
        if (!repository.deleteById(id)) {
            throw new NotFoundException("Autor no encontrado con id: " + id);
        }
    }

    @Override
    public Autor findById(Long id) {
        Autor entity = repository.findById(id);
        if (entity == null) {
            throw new NotFoundException("Autor no encontrado con id: " + id);
        }
        return entity;
    }

    @Override
    public List<Autor> findAll() {
        return repository.listAll();
    }
}
