package player.infrastructure;

import player.domain.*;

public class PlayerPersistenceMapper {
    public PlayerPersistenceModel toPersistence(Player player){
        return new PlayerPersistenceModel(
                player.getId().getValue(),
                player.getEmail().getValue(),
                player.getPseudonyme().getValue(),
                player.getMotDePasse().getValue()
        );
    }

    public Player toDomain(PlayerPersistenceModel model){
        return new Player(
                new PlayerId(model.playerId()),
                new Pseudonyme(model.pseudonyme()),
                new Email(model.email()),
                new MotDePasse(model.motDePasse())
        );
    }
}
