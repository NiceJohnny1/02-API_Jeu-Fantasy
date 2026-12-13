package player.api;

import player.application.CreateAccountUseCaseCommand;
import player.domain.Email;
import player.domain.MotDePasse;
import player.domain.Pseudonyme;

import java.util.Objects;

public class PlayerApiMapper {

    public CreateAccountUseCaseCommand toCommand(CreatePlayerRequest request) {
        return new CreateAccountUseCaseCommand(
                new Email(request.email),
                new MotDePasse(request.motDePasse),
                new Pseudonyme(request.pseudonyme)
        );
    }
}
