package player.application;

import player.domain.Email;
import player.domain.MotDePasse;
import player.domain.Pseudonyme;

public class CreateAccountUseCaseCommand {
    final Email email;
    MotDePasse mdp;
    Pseudonyme pseudo;

    public CreateAccountUseCaseCommand(Email email, MotDePasse mdp, Pseudonyme pseudo) {
        this.email = email;
        this.mdp = mdp;
        this.pseudo = pseudo;
    }
}
