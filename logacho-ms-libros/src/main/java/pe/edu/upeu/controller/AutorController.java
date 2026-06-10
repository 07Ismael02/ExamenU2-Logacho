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
import pe.edu.upeu.entity.Autor;
import pe.edu.upeu.services.AutorService;

import java.util.List;

@Path("/autores")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class AutorController {

    @Inject
    AutorService service;

    @GET
    public List<Autor> list() {
        return service.findAll();
    }

    @GET
    @Path("/{id}")
    public Autor get(@PathParam("id") Long id) {
        return service.findById(id);
    }

    @POST
    public Autor create(Autor autor) {
        return service.create(autor);
    }

    @PUT
    @Path("/{id}")
    public Autor update(@PathParam("id") Long id, Autor autor) {
        return service.update(id, autor);
    }

    @DELETE
    @Path("/{id}")
    public void delete(@PathParam("id") Long id) {
        service.delete(id);
    }
}
