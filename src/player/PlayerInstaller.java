package player;

import org.glassfish.jersey.server.ResourceConfig;
import player.api.PlayerController;
import player.api.PlayerExceptionMapper;
import player.application.CreateAccountUseCase;
import player.application.PlayerOutputMapper;
import player.domain.PlayerRepository;
import player.infrastructure.InMemoryPlayerRepository;
import player.infrastructure.PlayerPersistenceMapper;

public class PlayerInstaller {
    private final PlayerRepository playerRepository;

    public PlayerInstaller(){
        this.playerRepository = new InMemoryPlayerRepository(new PlayerPersistenceMapper());
    }

    public void install(ResourceConfig resourceConfig){
        CreateAccountUseCase createAccountUseCase = new CreateAccountUseCase(playerRepository);
        resourceConfig.register(new PlayerController(createAccountUseCase));

        resourceConfig.register(new PlayerExceptionMapper());
    }
}
