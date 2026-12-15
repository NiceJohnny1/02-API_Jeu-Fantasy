package Lobby.api;

import Lobby.domain.Exception.LobbyPleinException;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;

@Provider
public class LobbyPleinExceptionMapper implements ExceptionMapper<LobbyPleinException> {
    private static final int LOBBY_FULL = 409;

    @Override
    public Response toResponse(LobbyPleinException exception) {
        return Response.status(LOBBY_FULL)
                .type(MediaType.TEXT_PLAIN)
                .entity(exception.getMessage())
                .build();
    }
}
