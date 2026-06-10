package pe.edu.upeu.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Column;
import jakarta.persistence.Table;
import java.time.LocalDate;

@Entity
@Table(name = "res_reserva")
public class Reserva {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_reserva")
    public Long idReserva;

    @Column(name = "nombre_usuario")
    public String nombreUsuario;

    @Column(name = "id_libro")
    public Long idLibro;

    @Column(name = "fecha_reserva")
    public LocalDate fechaReserva;

    @Column(name = "fecha_expiracion")
    public LocalDate fechaExpiracion;

    @Column(name = "estado")
    public String estado;
}
