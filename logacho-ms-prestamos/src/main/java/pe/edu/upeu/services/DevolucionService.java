package pe.edu.upeu.services;

import pe.edu.upeu.entity.Devolucion;
import java.util.List;

public interface DevolucionService {
    Devolucion create(Devolucion devolucion);
    Devolucion update(Long id, Devolucion devolucion);
    void delete(Long id);
    Devolucion findById(Long id);
    List<Devolucion> findAll();
}
