package Lobby;

import Lobby.api.JoueurDejaDansAutreLobbyExceptionMapper;
import Lobby.api.LobbyExceptionMapper;
import Lobby.api.LobbyResource;
import Lobby.application.CreateLobbyUseCase;
import Lobby.application.JoinLobbyUseCase;
import Lobby.application.LobbyOutputMapper;
import Lobby.domain.LobbyRepository;
import Lobby.infrastructure.InMemoryLobbyRepository;
import Lobby.infrastructure.LobbyPersistenceMapper;
import org.glassfish.jersey.server.ResourceConfig;

public class LobbyInstaller {
    private final LobbyRepository lobbyRepository;

    public LobbyInstaller() {
        this.lobbyRepository = new InMemoryLobbyRepository(new LobbyPersistenceMapper());
    }

    public void install(ResourceConfig resourceConfig) {
        LobbyOutputMapper outputMapper = new LobbyOutputMapper();

        CreateLobbyUseCase createLobbyUseCase = new CreateLobbyUseCase(lobbyRepository, outputMapper);
        JoinLobbyUseCase joinLobbyUseCase = new JoinLobbyUseCase(lobbyRepository, outputMapper);

        resourceConfig.register(new LobbyResource(createLobbyUseCase, joinLobbyUseCase));

        resourceConfig.register(new LobbyExceptionMapper());
        resourceConfig.register(new JoueurDejaDansAutreLobbyExceptionMapper());
    }
}
