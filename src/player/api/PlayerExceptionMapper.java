package player.api;

import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import player.domain.exception.PlayerNotFoundException;

public class PlayerExceptionMapper implements ExceptionMapper<PlayerNotFoundException>{
    private static final int UNPROCESSABLE_CONTENT = 422;

    @Override
    public Response toResponse(PlayerNotFoundException exception) {
        return Response.status(UNPROCESSABLE_CONTENT)
                .type(MediaType.TEXT_PLAIN)
                .entity(exception.getMessage())
                .build();
    }
}
