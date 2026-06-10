package pe.edu.upeu.services;

import pe.edu.upeu.entity.Reserva;
import java.util.List;

public interface ReservaService {
    Reserva create(Reserva reserva);
    Reserva update(Long id, Reserva reserva);
    void delete(Long id);
    Reserva findById(Long id);
    List<Reserva> findAll();
}
