package pe.edu.upeu.services;

import pe.edu.upeu.entity.DetallePrestamo;
import java.util.List;

public interface DetallePrestamoService {
    DetallePrestamo create(DetallePrestamo detalle);
    DetallePrestamo update(Long id, DetallePrestamo detalle);
    void delete(Long id);
    DetallePrestamo findById(Long id);
    List<DetallePrestamo> findAll();
}
