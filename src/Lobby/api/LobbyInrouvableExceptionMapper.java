package Lobby.api;

import Lobby.domain.Exception.LobbyIntrouvableException;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;

@Provider
public class LobbyInrouvableExceptionMapper implements ExceptionMapper<LobbyIntrouvableException>  {
    @Override
    public Response toResponse(LobbyIntrouvableException exception) {
        return Response.status(CodesErreursApi.LOBBY_NOT_FOUND.getNumero())
                .type(MediaType.TEXT_PLAIN)
                .entity(new ExceptionOutput(CodesErreursApi.LOBBY_NOT_FOUND.name(), exception.getMessage()))
                .build();
    }
}
