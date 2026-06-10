package pe.edu.upeu.services;

import pe.edu.upeu.entity.Prestamo;
import java.util.List;

public interface PrestamoService {
    Prestamo create(Prestamo prestamo);
    Prestamo update(Long id, Prestamo prestamo);
    void delete(Long id);
    Prestamo findById(Long id);
    List<Prestamo> findAll();
}
