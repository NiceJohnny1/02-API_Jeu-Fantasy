package Lobby.api;

import Lobby.domain.Exception.LobbyException;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;

@Provider
public class LobbyExceptionMapper implements ExceptionMapper<LobbyException> {
    @Override
    public Response toResponse(LobbyException exception) {
        return Response.status(CodesErreursApi.UNPROCESSABLE_CONTENT.getNumero())
                .type(MediaType.TEXT_PLAIN)
                .entity(new ExceptionOutput(CodesErreursApi.UNPROCESSABLE_CONTENT.name(), exception.getMessage()))
                .build();
    }
}
