package Lobby.api;

import Lobby.application.CreateLobbyCommand;
import Lobby.application.CreateLobbyUseCase;
import Lobby.application.LobbyOutput;
import jakarta.validation.constraints.NotNull;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.UriInfo;

import java.net.URI;

@Path("/lobbies")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class LobbyResource {
    private final CreateLobbyUseCase createLobbyUseCase;


    public LobbyResource(CreateLobbyUseCase createLobbyUseCase) {
        this.createLobbyUseCase = createLobbyUseCase;
    }

    @POST
    public Response createLobby(
            @HeaderParam("IdJoueur") @NotNull String idJoueur,
            @HeaderParam("Pseudonyme") @NotNull String pseudonymeJoueur,
            @Context UriInfo uriInfo
            ) {
        CreateLobbyCommand command = new CreateLobbyCommand(idJoueur, pseudonymeJoueur);

        LobbyOutput lobby = createLobbyUseCase.execute(command);

        URI location = uriInfo.getAbsolutePathBuilder().path(lobby.id()).build();

        return Response.created(location).build();
    }
}
