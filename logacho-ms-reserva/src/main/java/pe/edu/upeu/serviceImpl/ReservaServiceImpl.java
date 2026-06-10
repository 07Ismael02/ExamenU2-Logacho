package pe.edu.upeu.serviceImpl;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import pe.edu.upeu.entity.Reserva;
import pe.edu.upeu.errors.NotFoundException;
import pe.edu.upeu.repository.ReservaRepository;
import pe.edu.upeu.services.ReservaService;

import java.time.LocalDate;
import java.util.List;

@ApplicationScoped
public class ReservaServiceImpl implements ReservaService {

    @Inject
    ReservaRepository repository;

    @Override
    @Transactional
    public Reserva create(Reserva reserva) {
        if (reserva.fechaReserva == null) {
            reserva.fechaReserva = LocalDate.now();
        }
        repository.persist(reserva);
        return reserva;
    }

    @Override
    @Transactional
    public Reserva update(Long id, Reserva reserva) {
        Reserva entity = findById(id);
        entity.nombreUsuario = reserva.nombreUsuario;
        entity.idLibro = reserva.idLibro;
        entity.fechaReserva = reserva.fechaReserva;
        entity.fechaExpiracion = reserva.fechaExpiracion;
        entity.estado = reserva.estado;
        return entity;
    }

    @Override
    @Transactional
    public void delete(Long id) {
        if (!repository.deleteById(id)) {
            throw new NotFoundException("Reserva no encontrada con id: " + id);
        }
    }

    @Override
    public Reserva findById(Long id) {
        Reserva entity = repository.findById(id);
        if (entity == null) {
            throw new NotFoundException("Reserva no encontrada con id: " + id);
        }
        return entity;
    }

    @Override
    public List<Reserva> findAll() {
        return repository.listAll();
    }
}
