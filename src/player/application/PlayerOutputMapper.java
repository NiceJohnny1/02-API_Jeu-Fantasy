package player.application;

import player.domain.Player;
import player.infrastructure.PlayerPersistenceModel;

public class PlayerOutputMapper {
    public PlayerOutput toOutput(Player player){
        return new PlayerOutput(
                player.getId().getValue(),
                player.getPseudonyme().getValue(),
                player.getEmail().getValue(),
                player.getMotDePasse().getValue()
        );
    }
}
