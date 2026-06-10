package pe.edu.upeu.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Column;
import jakarta.persistence.Table;
import java.time.LocalDate;

@Entity
@Table(name = "pre_prestamo")
public class Prestamo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_prestamo")
    public Long idPrestamo;

    @Column(name = "nombre_usuario")
    public String nombreUsuario;

    @Column(name = "fecha_prestamo")
    public LocalDate fechaPrestamo;

    @Column(name = "fecha_vencimiento")
    public LocalDate fechaVencimiento;

    @Column(name = "fecha_devolucion")
    public LocalDate fechaDevolucion;

    @Column(name = "estado")
    public String estado;
}
