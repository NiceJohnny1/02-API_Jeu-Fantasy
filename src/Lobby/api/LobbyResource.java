package Lobby.api;

import Lobby.application.*;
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
    private final JoinLobbyUseCase joinLobbyUseCase;

    public LobbyResource(CreateLobbyUseCase createLobbyUseCase, JoinLobbyUseCase joinLobbyUseCase) {
        this.createLobbyUseCase = createLobbyUseCase;
        this.joinLobbyUseCase = joinLobbyUseCase;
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

    @POST
    @Path("{lobbyId}/players")
    public Response joinLobby(
            @HeaderParam("IdJoueur") @NotNull String idJoueur,
            @HeaderParam("Pseudonyme") @NotNull String pseudonymeJoueur,
            @PathParam("lobbyId") String idLobby,
            @Context UriInfo uriInfo
    ) {
        JoinLobbyCommand command = new JoinLobbyCommand(idJoueur, pseudonymeJoueur, idLobby);

        LobbyOutput lobby = joinLobbyUseCase.execute(command);

        URI location = uriInfo.getAbsolutePathBuilder().path(lobby.id()).build();

        return Response.created(location).build();
    }
}
