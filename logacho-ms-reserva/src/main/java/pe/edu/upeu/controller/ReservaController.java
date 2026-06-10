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
import pe.edu.upeu.entity.Reserva;
import pe.edu.upeu.services.ReservaService;

import java.util.List;

@Path("/reservas")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class ReservaController {

    @Inject
    ReservaService service;

    @GET
    public List<Reserva> list() {
        return service.findAll();
    }

    @GET
    @Path("/{id}")
    public Reserva get(@PathParam("id") Long id) {
        return service.findById(id);
    }

    @POST
    public Reserva create(Reserva reserva) {
        return service.create(reserva);
    }

    @PUT
    @Path("/{id}")
    public Reserva update(@PathParam("id") Long id, Reserva reserva) {
        return service.update(id, reserva);
    }

    @DELETE
    @Path("/{id}")
    public void delete(@PathParam("id") Long id) {
        service.delete(id);
    }
}
