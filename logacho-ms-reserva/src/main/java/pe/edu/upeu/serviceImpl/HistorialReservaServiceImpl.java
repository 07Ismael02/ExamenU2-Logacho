package pe.edu.upeu.serviceImpl;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import pe.edu.upeu.entity.HistorialReserva;
import pe.edu.upeu.errors.NotFoundException;
import pe.edu.upeu.repository.HistorialReservaRepository;
import pe.edu.upeu.services.HistorialReservaService;

import java.time.LocalDate;
import java.util.List;

@ApplicationScoped
public class HistorialReservaServiceImpl implements HistorialReservaService {

    @Inject
    HistorialReservaRepository repository;

    @Override
    @Transactional
    public HistorialReserva create(HistorialReserva historial) {
        if (historial.fechaCambio == null) {
            historial.fechaCambio = LocalDate.now();
        }
        repository.persist(historial);
        return historial;
    }

    @Override
    @Transactional
    public HistorialReserva update(Long id, HistorialReserva historial) {
        HistorialReserva entity = findById(id);
        entity.idReserva = historial.idReserva;
        entity.estadoAnterior = historial.estadoAnterior;
        entity.estadoNuevo = historial.estadoNuevo;
        entity.fechaCambio = historial.fechaCambio;
        entity.observacion = historial.observacion;
        return entity;
    }

    @Override
    @Transactional
    public void delete(Long id) {
        if (!repository.deleteById(id)) {
            throw new NotFoundException("Historial no encontrado con id: " + id);
        }
    }

    @Override
    public HistorialReserva findById(Long id) {
        HistorialReserva entity = repository.findById(id);
        if (entity == null) {
            throw new NotFoundException("Historial no encontrado con id: " + id);
        }
        return entity;
    }

    @Override
    public List<HistorialReserva> findAll() {
        return repository.listAll();
    }
}
