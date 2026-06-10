package pe.edu.upeu.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Column;
import jakarta.persistence.Table;

@Entity
@Table(name = "lib_libro")
public class Libro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_libro")
    public Long idLibro;

    @Column(name = "titulo")
    public String titulo;

    @Column(name = "isbn")
    public String isbn;

    @Column(name = "anio_publicacion")
    public Integer anioPublicacion;

    @Column(name = "estado")
    public String estado;

    @Column(name = "stock_total")
    public Integer stockTotal;

    @Column(name = "stock_disponible")
    public Integer stockDisponible;

    @Column(name = "id_categoria")
    public Long idCategoria;

    @Column(name = "id_autor")
    public Long idAutor;
}
