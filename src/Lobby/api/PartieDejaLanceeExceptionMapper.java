package Lobby.api;

import Lobby.domain.Exception.PartieDejaLanceeException;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;

@Provider
public class PartieDejaLanceeExceptionMapper implements ExceptionMapper<PartieDejaLanceeException> {
    private static final int GAME_ALREADY_STARTED = 409;

    @Override
    public Response toResponse(PartieDejaLanceeException exception) {
        return Response.status(GAME_ALREADY_STARTED)
                .type(MediaType.TEXT_PLAIN)
                .entity(exception.getMessage())
                .build();
    }
}
