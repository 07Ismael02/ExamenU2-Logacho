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
import pe.edu.upeu.entity.Devolucion;
import pe.edu.upeu.services.DevolucionService;

import java.util.List;

@Path("/devoluciones")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class DevolucionController {

    @Inject
    DevolucionService service;

    @GET
    public List<Devolucion> list() {
        return service.findAll();
    }

    @GET
    @Path("/{id}")
    public Devolucion get(@PathParam("id") Long id) {
        return service.findById(id);
    }

    @POST
    public Devolucion create(Devolucion devolucion) {
        return service.create(devolucion);
    }

    @PUT
    @Path("/{id}")
    public Devolucion update(@PathParam("id") Long id, Devolucion devolucion) {
        return service.update(id, devolucion);
    }

    @DELETE
    @Path("/{id}")
    public void delete(@PathParam("id") Long id) {
        service.delete(id);
    }
}
