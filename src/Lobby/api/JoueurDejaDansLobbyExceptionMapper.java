package Lobby.api;

import Lobby.domain.Exception.JoueurDejaDansLobbyException;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;

@Provider
public class JoueurDejaDansLobbyExceptionMapper implements ExceptionMapper<JoueurDejaDansLobbyException> {
    private static final int ALREADY_MEMBER = 409;

    @Override
    public Response toResponse(JoueurDejaDansLobbyException exception) {
        return Response.status(ALREADY_MEMBER)
                .type(MediaType.TEXT_PLAIN)
                .entity(exception.getMessage())
                .build();
    }
}
