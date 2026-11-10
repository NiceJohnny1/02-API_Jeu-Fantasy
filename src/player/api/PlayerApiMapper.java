package player.api;

import player.application.CreateAccountUseCaseCommand;
import player.domain.Email;
import player.domain.MotDePasse;
import player.domain.Pseudonyme;

public class PlayerApiMapper {
    PlayerApiMapper(){
        // Classe utilitaire : pas d<instanciation
    }

    public CreateAccountUseCaseCommand toCommand(CreatePlayerRequest request) {
        return new CreateAccountUseCaseCommand(
                new Email(request.email),
                new MotDePasse(request.motDePasse),
                new Pseudonyme(request.pseudonyme)
        );
    }
}
