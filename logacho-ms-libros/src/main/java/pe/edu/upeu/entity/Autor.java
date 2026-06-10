package pe.edu.upeu.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Column;
import jakarta.persistence.Table;

@Entity
@Table(name = "lib_autor")
public class Autor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_autor")
    public Long idAutor;

    @Column(name = "nombres")
    public String nombres;

    @Column(name = "apellidos")
    public String apellidos;

    @Column(name = "nacionalidad")
    public String nacionalidad;
}
