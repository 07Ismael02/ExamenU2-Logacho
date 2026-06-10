package pe.edu.upeu.serviceImpl;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import pe.edu.upeu.entity.Prestamo;
import pe.edu.upeu.errors.NotFoundException;
import pe.edu.upeu.repository.PrestamoRepository;
import pe.edu.upeu.services.PrestamoService;

import java.time.LocalDate;
import java.util.List;

@ApplicationScoped
public class PrestamoServiceImpl implements PrestamoService {

    @Inject
    PrestamoRepository repository;

    @Override
    @Transactional
    public Prestamo create(Prestamo prestamo) {
        if (prestamo.fechaPrestamo == null) {
            prestamo.fechaPrestamo = LocalDate.now();
        }
        repository.persist(prestamo);
        return prestamo;
    }

    @Override
    @Transactional
    public Prestamo update(Long id, Prestamo prestamo) {
        Prestamo entity = findById(id);
        entity.nombreUsuario = prestamo.nombreUsuario;
        entity.fechaPrestamo = prestamo.fechaPrestamo;
        entity.fechaVencimiento = prestamo.fechaVencimiento;
        entity.fechaDevolucion = prestamo.fechaDevolucion;
        entity.estado = prestamo.estado;
        return entity;
    }

    @Override
    @Transactional
    public void delete(Long id) {
        if (!repository.deleteById(id)) {
            throw new NotFoundException("Prestamo no encontrado con id: " + id);
        }
    }

    @Override
    public Prestamo findById(Long id) {
        Prestamo entity = repository.findById(id);
        if (entity == null) {
            throw new NotFoundException("Prestamo no encontrado con id: " + id);
        }
        return entity;
    }

    @Override
    public List<Prestamo> findAll() {
        return repository.listAll();
    }
}
