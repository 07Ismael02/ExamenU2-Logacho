package pe.edu.upeu.repository;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import pe.edu.upeu.entity.HistorialReserva;

@ApplicationScoped
public class HistorialReservaRepository implements PanacheRepository<HistorialReserva> {
}
