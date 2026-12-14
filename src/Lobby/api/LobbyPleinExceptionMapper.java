package Lobby.api;

import Lobby.domain.Exception.LobbyPleinException;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;

@Provider
public class LobbyPleinExceptionMapper implements ExceptionMapper<LobbyPleinException> {
    @Override
    public Response toResponse(LobbyPleinException exception) {
        return Response.status(CodesErreursApi.LOBBY_FULL.getNumero())
                .type(MediaType.TEXT_PLAIN)
                .entity(new ExceptionOutput(CodesErreursApi.LOBBY_FULL.name(), exception.getMessage()))
                .build();
    }
}
