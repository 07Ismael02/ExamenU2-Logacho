package pe.edu.upeu.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Column;
import jakarta.persistence.Table;
import java.time.LocalDate;

@Entity
@Table(name = "res_historial_reserva")
public class HistorialReserva {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_historial")
    public Long idHistorial;

    @Column(name = "id_reserva")
    public Long idReserva;

    @Column(name = "estado_anterior")
    public String estadoAnterior;

    @Column(name = "estado_nuevo")
    public String estadoNuevo;

    @Column(name = "fecha_cambio")
    public LocalDate fechaCambio;

    @Column(name = "observacion")
    public String observacion;
}
