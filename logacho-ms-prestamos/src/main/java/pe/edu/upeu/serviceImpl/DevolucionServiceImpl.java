package pe.edu.upeu.serviceImpl;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import pe.edu.upeu.entity.Devolucion;
import pe.edu.upeu.errors.NotFoundException;
import pe.edu.upeu.repository.DevolucionRepository;
import pe.edu.upeu.services.DevolucionService;

import java.time.LocalDate;
import java.util.List;

@ApplicationScoped
public class DevolucionServiceImpl implements DevolucionService {

    @Inject
    DevolucionRepository repository;

    @Override
    @Transactional
    public Devolucion create(Devolucion devolucion) {
        if (devolucion.fechaDevolucion == null) {
            devolucion.fechaDevolucion = LocalDate.now();
        }
        repository.persist(devolucion);
        return devolucion;
    }

    @Override
    @Transactional
    public Devolucion update(Long id, Devolucion devolucion) {
        Devolucion entity = findById(id);
        entity.idPrestamo = devolucion.idPrestamo;
        entity.fechaDevolucion = devolucion.fechaDevolucion;
        entity.estado = devolucion.estado;
        entity.observacion = devolucion.observacion;
        return entity;
    }

    @Override
    @Transactional
    public void delete(Long id) {
        if (!repository.deleteById(id)) {
            throw new NotFoundException("Devolucion no encontrada con id: " + id);
        }
    }

    @Override
    public Devolucion findById(Long id) {
        Devolucion entity = repository.findById(id);
        if (entity == null) {
            throw new NotFoundException("Devolucion no encontrada con id: " + id);
        }
        return entity;
    }

    @Override
    public List<Devolucion> findAll() {
        return repository.listAll();
    }
}
