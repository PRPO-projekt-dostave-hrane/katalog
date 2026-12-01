package si.unilj.fri.prpo.katalog.api.napake;

import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.UriInfo;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;

import si.unilj.fri.prpo.katalog.api.model.Problem;
import si.unilj.fri.prpo.katalog.services.izjeme.DomenskaException;
import si.unilj.fri.prpo.katalog.services.izjeme.NiNajdenoException;
import si.unilj.fri.prpo.katalog.services.izjeme.VerzijaException;

@Provider 
public class DomenskaNapakaMapper implements ExceptionMapper<DomenskaException> {
    @Context 
    UriInfo uriInfo;

    @Override 
    public Response toResponse(DomenskaException e) {
        Response.Status statusInfo = switch (e) {
            case NiNajdenoException n -> Response.Status.NOT_FOUND;
            case VerzijaException v -> Response.Status.PRECONDITION_FAILED;
            default -> Response.Status.INTERNAL_SERVER_ERROR;
        };
        int status = statusInfo.getStatusCode();

        Problem problem = new Problem()
        .type(HttpNapakaMapper.tip(status))
        .title(HttpNapakaMapper.naslov(status, statusInfo))
        .status(status)
        .detail(e.getMessage())
        .instance(uriInfo.getRequestUri().getPath());

        return Response.status(status)
        .type("application/problem+json")
        .entity(problem)
        .build();
    }
}
