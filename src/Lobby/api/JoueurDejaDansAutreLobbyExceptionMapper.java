package Lobby.api;

import Lobby.domain.Exception.JoueurDejaDansAutreLobbyException;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;

@Provider
public class JoueurDejaDansAutreLobbyExceptionMapper implements ExceptionMapper<JoueurDejaDansAutreLobbyException> {
    private static final int ALREADY_IN_LOBBY = 409;

    @Override
    public Response toResponse(JoueurDejaDansAutreLobbyException exception) {
        return Response.status(ALREADY_IN_LOBBY)
                .type(MediaType.TEXT_PLAIN)
                .entity(exception.getMessage())
                .build();
    }
}
