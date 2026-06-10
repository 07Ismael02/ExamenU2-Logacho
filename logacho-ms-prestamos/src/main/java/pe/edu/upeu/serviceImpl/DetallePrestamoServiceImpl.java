package pe.edu.upeu.serviceImpl;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import pe.edu.upeu.entity.DetallePrestamo;
import pe.edu.upeu.errors.NotFoundException;
import pe.edu.upeu.repository.DetallePrestamoRepository;
import pe.edu.upeu.services.DetallePrestamoService;

import java.util.List;

@ApplicationScoped
public class DetallePrestamoServiceImpl implements DetallePrestamoService {

    @Inject
    DetallePrestamoRepository repository;

    @Override
    @Transactional
    public DetallePrestamo create(DetallePrestamo detalle) {
        repository.persist(detalle);
        return detalle;
    }

    @Override
    @Transactional
    public DetallePrestamo update(Long id, DetallePrestamo detalle) {
        DetallePrestamo entity = findById(id);
        entity.idPrestamo = detalle.idPrestamo;
        entity.idLibro = detalle.idLibro;
        entity.cantidad = detalle.cantidad;
        return entity;
    }

    @Override
    @Transactional
    public void delete(Long id) {
        if (!repository.deleteById(id)) {
            throw new NotFoundException("Detalle no encontrado con id: " + id);
        }
    }

    @Override
    public DetallePrestamo findById(Long id) {
        DetallePrestamo entity = repository.findById(id);
        if (entity == null) {
            throw new NotFoundException("Detalle no encontrado con id: " + id);
        }
        return entity;
    }

    @Override
    public List<DetallePrestamo> findAll() {
        return repository.listAll();
    }
}
