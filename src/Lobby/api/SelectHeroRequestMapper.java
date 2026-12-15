package Lobby.api;

import Lobby.api.dto.SelectHeroRequest;
import Lobby.application.SelectHeroCommand;

public class SelectHeroRequestMapper {
    public SelectHeroCommand toCommand(
            String idJoueurInitiateur,
            String pseudonymeJoueur,
            String idLobby,
            String idJoueurReceveur,
            SelectHeroRequest request
    ) {
        return new SelectHeroCommand(
                idJoueurInitiateur,
                pseudonymeJoueur,
                idLobby,
                idJoueurReceveur,
                request.idHeros()
        );
    }
}
