package pe.edu.upeu.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Column;
import jakarta.persistence.Table;

@Entity
@Table(name = "pre_detalle_prestamo")
public class DetallePrestamo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_detalle")
    public Long idDetalle;

    @Column(name = "id_prestamo")
    public Long idPrestamo;

    @Column(name = "id_libro")
    public Long idLibro;

    @Column(name = "cantidad")
    public Integer cantidad;
}
