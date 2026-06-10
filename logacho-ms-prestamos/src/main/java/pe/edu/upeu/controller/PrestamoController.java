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
import pe.edu.upeu.entity.Prestamo;
import pe.edu.upeu.services.PrestamoService;

import java.util.List;

@Path("/prestamos")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class PrestamoController {

    @Inject
    PrestamoService service;

    @GET
    public List<Prestamo> list() {
        return service.findAll();
    }

    @GET
    @Path("/{id}")
    public Prestamo get(@PathParam("id") Long id) {
        return service.findById(id);
    }

    @POST
    public Prestamo create(Prestamo prestamo) {
        return service.create(prestamo);
    }

    @PUT
    @Path("/{id}")
    public Prestamo update(@PathParam("id") Long id, Prestamo prestamo) {
        return service.update(id, prestamo);
    }

    @DELETE
    @Path("/{id}")
    public void delete(@PathParam("id") Long id) {
        service.delete(id);
    }
}
