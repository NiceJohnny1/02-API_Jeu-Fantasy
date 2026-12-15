package Lobby.api;

import Lobby.api.dto.SelectHeroRequest;
import Lobby.application.*;
import jakarta.validation.Valid;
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
    private final SelectHeroRequestMapper selectHeroRequestMapper;
    private final SelectHeroUseCase selectHeroUseCase;
    private final LobbyResponseMapper lobbyResponseMapper;

    public LobbyResource(
            CreateLobbyUseCase createLobbyUseCase,
            JoinLobbyUseCase joinLobbyUseCase,
            SelectHeroRequestMapper selectHeroRequestMapper,
            SelectHeroUseCase selectHeroUseCase,
            LobbyResponseMapper lobbyResponseMapper
    ) {
        this.createLobbyUseCase = createLobbyUseCase;
        this.joinLobbyUseCase = joinLobbyUseCase;
        this.selectHeroRequestMapper = selectHeroRequestMapper;
        this.selectHeroUseCase = selectHeroUseCase;
        this.lobbyResponseMapper = lobbyResponseMapper;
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

    @PUT
    @Path("{lobbyId}/players/players/{playerId}/hero")
    public Response selectHero(
            @HeaderParam("IdJoueur") @NotNull String idJoueurInitiateur,
            @HeaderParam("Pseudonyme") @NotNull String pseudonymeJoueur,
            @PathParam("lobbyId") String idLobby,
            @PathParam("playerId") String idJoueurReceveur,
            @NotNull @Valid SelectHeroRequest request
            ) {
        SelectHeroCommand command = selectHeroRequestMapper.toCommand(
                idJoueurInitiateur,
                pseudonymeJoueur,
                idLobby,
                idJoueurReceveur,
                request
        );

        LobbyOutput lobby = selectHeroUseCase.execute(command);

        return Response.ok(lobbyResponseMapper.toResponse(lobby)).build();
    }
}
