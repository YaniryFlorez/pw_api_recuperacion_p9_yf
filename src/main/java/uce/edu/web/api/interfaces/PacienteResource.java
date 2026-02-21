package uce.edu.web.api.interfaces;

import java.util.List;
import java.util.stream.Collectors;

import jakarta.annotation.security.RolesAllowed;
import jakarta.inject.Inject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.UriInfo;
import uce.edu.web.api.application.PacienteService;
import uce.edu.web.api.application.Representation.Link;
import uce.edu.web.api.application.Representation.PacienteRepresentation;

@Path("/pacientes")
public class PacienteResource {

    @Inject
    PacienteService pacienteService;

    @Context
    private UriInfo uriInfo;

    @GET
    @Path("")
    @RolesAllowed("admin")
    @Produces(MediaType.APPLICATION_JSON)
    public Response todos() {
        List<PacienteRepresentation> lista = pacienteService.obtenerTodos();
        List<PacienteRepresentation> listaConLinks = lista.stream()
                .map(this::addLinks)
                .collect(Collectors.toList());
        return Response.ok(listaConLinks).build();
    }

    @POST
    @Path("")
    @RolesAllowed("admin")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response guardar(PacienteRepresentation paciente) {
        pacienteService.crearPaciente(paciente);
        return Response.status(Response.Status.CREATED).build();
    }

    @GET
    @Path("/{id}")
    @RolesAllowed("admin")
    @Produces(MediaType.APPLICATION_JSON)
    public Response mostrarPorId(@PathParam("id") Integer id) {
        PacienteRepresentation paciente = pacienteService.obtenerPorId(id);
        if (paciente == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.ok(paciente).build();
    }

    private PacienteRepresentation addLinks(PacienteRepresentation paciente) {
        String self = this.uriInfo.getBaseUriBuilder()
                .path("pacientes")
                .path(paciente.id.toString())
                .build()
                .toString();

        paciente.setLinks(List.of(new Link("self", self)));
        return paciente;
    }
}
