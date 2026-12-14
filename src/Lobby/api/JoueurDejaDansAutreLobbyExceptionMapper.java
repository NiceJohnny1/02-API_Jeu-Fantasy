package Lobby.api;

import Lobby.domain.Exception.JoueurDejaDansAutreLobbyException;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;

@Provider
public class JoueurDejaDansAutreLobbyExceptionMapper implements ExceptionMapper<JoueurDejaDansAutreLobbyException> {
    @Override
    public Response toResponse(JoueurDejaDansAutreLobbyException exception) {
        return Response.status(CodesErreursApi.ALREADY_IN_LOBBY.getNumero())
                .type(MediaType.TEXT_PLAIN)
                .entity(new ExceptionOutput(CodesErreursApi.ALREADY_IN_LOBBY.name(), exception.getMessage()))
                .build();
    }
}
