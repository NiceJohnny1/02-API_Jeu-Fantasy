package player.application;

import player.domain.Player;
import player.domain.PlayerId;
import player.domain.PlayerRepository;

public class CreateAccountUseCase {
    private final PlayerRepository repo;

    public CreateAccountUseCase(PlayerRepository repo){
        this.repo = repo;
    }

    public String execute(CreateAccountUseCaseCommand command) {
        if (repo.isUsed(command.email, command.pseudo)){
            throw new RuntimeException("Already used");
        }
        Player player = new Player (PlayerId.generate(), command.pseudo, command.email, command.mdp);
        repo.save(player);

        return player.getId().toString();
    }
}
