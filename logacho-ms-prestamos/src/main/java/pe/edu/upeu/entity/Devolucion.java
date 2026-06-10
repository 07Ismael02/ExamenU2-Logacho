package pe.edu.upeu.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Column;
import jakarta.persistence.Table;
import java.time.LocalDate;

@Entity
@Table(name = "pre_devolucion")
public class Devolucion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_devolucion")
    public Long idDevolucion;

    @Column(name = "id_prestamo")
    public Long idPrestamo;

    @Column(name = "fecha_devolucion")
    public LocalDate fechaDevolucion;

    @Column(name = "estado")
    public String estado;

    @Column(name = "observacion")
    public String observacion;
}
