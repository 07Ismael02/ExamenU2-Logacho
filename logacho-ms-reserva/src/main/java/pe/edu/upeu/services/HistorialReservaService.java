package pe.edu.upeu.services;

import pe.edu.upeu.entity.HistorialReserva;
import java.util.List;

public interface HistorialReservaService {
    HistorialReserva create(HistorialReserva historial);
    HistorialReserva update(Long id, HistorialReserva historial);
    void delete(Long id);
    HistorialReserva findById(Long id);
    List<HistorialReserva> findAll();
}
