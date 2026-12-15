package player;

import org.glassfish.jersey.server.ResourceConfig;
import player.api.PlayerController;
import player.api.PlayerExceptionMapper;
import player.application.CreateAccountUseCase;
import player.application.LoginUseCase;
import player.domain.PlayerRepository;
import player.infrastructure.InMemoryPlayerRepository;
import player.infrastructure.PlayerPersistenceMapper;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class PlayerInstaller {
    private final PlayerRepository playerRepository;
    private final Map<String, String> sessions;

    public PlayerInstaller() {
        this.playerRepository = new InMemoryPlayerRepository(new PlayerPersistenceMapper());
        this.sessions = new ConcurrentHashMap<>();
    }

    public void install(ResourceConfig resourceConfig) {
        CreateAccountUseCase createAccountUseCase = new CreateAccountUseCase(playerRepository);
        LoginUseCase loginUseCase = new LoginUseCase(playerRepository, sessions);

        resourceConfig.register(new PlayerController(createAccountUseCase, loginUseCase));
        resourceConfig.register(new PlayerExceptionMapper());
    }
}