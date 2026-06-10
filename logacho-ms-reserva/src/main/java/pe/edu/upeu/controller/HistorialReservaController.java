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
import pe.edu.upeu.entity.HistorialReserva;
import pe.edu.upeu.services.HistorialReservaService;

import java.util.List;

@Path("/historial-reservas")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class HistorialReservaController {

    @Inject
    HistorialReservaService service;

    @GET
    public List<HistorialReserva> list() {
        return service.findAll();
    }

    @GET
    @Path("/{id}")
    public HistorialReserva get(@PathParam("id") Long id) {
        return service.findById(id);
    }

    @POST
    public HistorialReserva create(HistorialReserva historial) {
        return service.create(historial);
    }

    @PUT
    @Path("/{id}")
    public HistorialReserva update(@PathParam("id") Long id, HistorialReserva historial) {
        return service.update(id, historial);
    }

    @DELETE
    @Path("/{id}")
    public void delete(@PathParam("id") Long id) {
        service.delete(id);
    }
}
