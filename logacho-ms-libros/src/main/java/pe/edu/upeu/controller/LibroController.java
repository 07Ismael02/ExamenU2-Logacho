package pe.edu.upeu.controller;

import jakarta.inject.Inject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import pe.edu.upeu.entity.Libro;
import pe.edu.upeu.services.LibroService;

import java.util.List;

@Path("/libros")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class LibroController {

    @Inject
    LibroService service;

    @GET
    public List<Libro> list() {
        return service.findAll();
    }

    @GET
    @Path("/{id}")
    public Libro get(@PathParam("id") Long id) {
        return service.findById(id);
    }

    @POST
    public Libro create(Libro libro) {
        return service.create(libro);
    }

    @PUT
    @Path("/{id}")
    public Libro update(@PathParam("id") Long id, Libro libro) {
        return service.update(id, libro);
    }

    @DELETE
    @Path("/{id}")
    public void delete(@PathParam("id") Long id) {
        service.delete(id);
    }

    @PUT
    @Path("/{id}/descontar/{cantidad}")
    public Libro descontarStock(@PathParam("id") Long id, @PathParam("cantidad") int cantidad) {
        return service.descontarStock(id, cantidad);
    }

    @PUT
    @Path("/{id}/aumentar/{cantidad}")
    public Libro aumentarStock(@PathParam("id") Long id, @PathParam("cantidad") int cantidad) {
        return service.aumentarStock(id, cantidad);
    }
}
