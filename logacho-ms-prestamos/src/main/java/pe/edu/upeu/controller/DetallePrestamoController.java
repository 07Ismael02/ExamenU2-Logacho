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
import pe.edu.upeu.entity.DetallePrestamo;
import pe.edu.upeu.services.DetallePrestamoService;

import java.util.List;

@Path("/detalle-prestamos")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class DetallePrestamoController {

    @Inject
    DetallePrestamoService service;

    @GET
    public List<DetallePrestamo> list() {
        return service.findAll();
    }

    @GET
    @Path("/{id}")
    public DetallePrestamo get(@PathParam("id") Long id) {
        return service.findById(id);
    }

    @POST
    public DetallePrestamo create(DetallePrestamo detalle) {
        return service.create(detalle);
    }

    @PUT
    @Path("/{id}")
    public DetallePrestamo update(@PathParam("id") Long id, DetallePrestamo detalle) {
        return service.update(id, detalle);
    }

    @DELETE
    @Path("/{id}")
    public void delete(@PathParam("id") Long id) {
        service.delete(id);
    }
}
