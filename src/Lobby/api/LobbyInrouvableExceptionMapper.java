package Lobby.api;

import Lobby.domain.Exception.LobbyIntrouvableException;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;

@Provider
public class LobbyInrouvableExceptionMapper implements ExceptionMapper<LobbyIntrouvableException>  {
    private static final int LOBBY_NOT_FOUND = 404;

    @Override
    public Response toResponse(LobbyIntrouvableException exception) {
        return Response.status(LOBBY_NOT_FOUND)
                .type(MediaType.TEXT_PLAIN)
                .entity(exception.getMessage())
                .build();
    }
}
