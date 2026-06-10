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
import pe.edu.upeu.entity.Categoria;
import pe.edu.upeu.services.CategoriaService;

import java.util.List;

@Path("/categorias")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class CategoriaController {

    @Inject
    CategoriaService service;

    @GET
    public List<Categoria> list() {
        return service.findAll();
    }

    @GET
    @Path("/{id}")
    public Categoria get(@PathParam("id") Long id) {
        return service.findById(id);
    }

    @POST
    public Categoria create(Categoria categoria) {
        return service.create(categoria);
    }

    @PUT
    @Path("/{id}")
    public Categoria update(@PathParam("id") Long id, Categoria categoria) {
        return service.update(id, categoria);
    }

    @DELETE
    @Path("/{id}")
    public void delete(@PathParam("id") Long id) {
        service.delete(id);
    }
}
