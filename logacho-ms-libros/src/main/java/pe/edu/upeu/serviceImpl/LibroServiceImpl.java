package pe.edu.upeu.serviceImpl;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import pe.edu.upeu.entity.Libro;
import pe.edu.upeu.errors.BadRequestException;
import pe.edu.upeu.errors.NotFoundException;
import pe.edu.upeu.repository.LibroRepository;
import pe.edu.upeu.services.LibroService;

import java.util.List;

@ApplicationScoped
public class LibroServiceImpl implements LibroService {

    @Inject
    LibroRepository repository;

    @Override
    @Transactional
    public Libro create(Libro libro) {
        if (libro.stockDisponible == null) {
            libro.stockDisponible = libro.stockTotal;
        }
        repository.persist(libro);
        return libro;
    }

    @Override
    @Transactional
    public Libro update(Long id, Libro libro) {
        Libro entity = findById(id);
        entity.titulo = libro.titulo;
        entity.isbn = libro.isbn;
        entity.anioPublicacion = libro.anioPublicacion;
        entity.estado = libro.estado;
        entity.stockTotal = libro.stockTotal;
        entity.stockDisponible = libro.stockDisponible;
        entity.idCategoria = libro.idCategoria;
        entity.idAutor = libro.idAutor;
        return entity;
    }

    @Override
    @Transactional
    public void delete(Long id) {
        if (!repository.deleteById(id)) {
            throw new NotFoundException("Libro no encontrado con id: " + id);
        }
    }

    @Override
    public Libro findById(Long id) {
        Libro entity = repository.findById(id);
        if (entity == null) {
            throw new NotFoundException("Libro no encontrado con id: " + id);
        }
        return entity;
    }

    @Override
    public List<Libro> findAll() {
        return repository.listAll();
    }

    @Override
    @Transactional
    public Libro descontarStock(Long id, int cantidad) {
        Libro libro = findById(id);
        if (cantidad <= 0) {
            throw new BadRequestException("La cantidad debe ser mayor a 0");
        }
        if (libro.stockDisponible == null || libro.stockDisponible < cantidad) {
            throw new BadRequestException("No hay stock disponible suficiente");
        }
        libro.stockDisponible = libro.stockDisponible - cantidad;
        return libro;
    }

    @Override
    @Transactional
    public Libro aumentarStock(Long id, int cantidad) {
        Libro libro = findById(id);
        if (cantidad <= 0) {
            throw new BadRequestException("La cantidad debe ser mayor a 0");
        }
        libro.stockDisponible = (libro.stockDisponible == null ? 0 : libro.stockDisponible) + cantidad;
        return libro;
    }
}
