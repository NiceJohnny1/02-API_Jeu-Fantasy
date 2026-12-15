package Lobby;

import Lobby.api.*;
import Lobby.application.CreateLobbyUseCase;
import Lobby.application.JoinLobbyUseCase;
import Lobby.application.LobbyOutputMapper;
import Lobby.application.SelectHeroUseCase;
import Lobby.domain.HerosGateway;
import Lobby.domain.LobbyRepository;
import Lobby.infrastructure.InMemoryLobbyRepository;
import Lobby.infrastructure.InProcessHerosGateway;
import Lobby.infrastructure.LobbyPersistenceMapper;
import Personnage.application.GetHerosInfosUseCase;
import org.glassfish.jersey.server.ResourceConfig;

public class LobbyInstaller {
    private final LobbyRepository lobbyRepository;
    private final GetHerosInfosUseCase getHerosInfosUseCase;

    public LobbyInstaller(GetHerosInfosUseCase getHerosInfosUseCase) {
        this.lobbyRepository = new InMemoryLobbyRepository(new LobbyPersistenceMapper());
        this.getHerosInfosUseCase = getHerosInfosUseCase;
    }

    public void install(ResourceConfig resourceConfig) {
        LobbyOutputMapper outputMapper = new LobbyOutputMapper();

        HerosGateway herosGateway = new InProcessHerosGateway(getHerosInfosUseCase);

        CreateLobbyUseCase createLobbyUseCase = new CreateLobbyUseCase(lobbyRepository, outputMapper);
        JoinLobbyUseCase joinLobbyUseCase = new JoinLobbyUseCase(lobbyRepository, outputMapper);
        SelectHeroUseCase selectHeroUseCase = new SelectHeroUseCase(lobbyRepository, herosGateway, outputMapper);

        resourceConfig.register(new LobbyResource(
                createLobbyUseCase,
                joinLobbyUseCase,
                new SelectHeroRequestMapper(),
                selectHeroUseCase,
                new LobbyResponseMapper()
        ));

        resourceConfig.register(new LobbyExceptionMapper());
        resourceConfig.register(new JoueurDejaDansAutreLobbyExceptionMapper());
    }
}
