package Lobby.api;

import Lobby.domain.Exception.PartieDejaLanceeException;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;

@Provider
public class PartieDejaLanceeExceptionMapper implements ExceptionMapper<PartieDejaLanceeException> {
    @Override
    public Response toResponse(PartieDejaLanceeException exception) {
        return Response.status(CodesErreursApi.GAME_ALREADY_STARTED.getNumero())
                .type(MediaType.TEXT_PLAIN)
                .entity(new ExceptionOutput(CodesErreursApi.GAME_ALREADY_STARTED.name(), exception.getMessage()))
                .build();
    }
}
