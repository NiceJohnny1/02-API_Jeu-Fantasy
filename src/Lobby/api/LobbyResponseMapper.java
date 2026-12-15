package Lobby.api;

import Lobby.api.dto.GetLobbyResponse;
import Lobby.application.JoueurDansLobbyOutput;
import Lobby.application.LobbyOutput;

import java.util.ArrayList;
import java.util.List;

public class LobbyResponseMapper {

    public GetLobbyResponse toResponse(LobbyOutput lobby) {
        List<GetLobbyResponse.JoueurDansLobbyResponse> listeJoueurs = new ArrayList<>();

        for (JoueurDansLobbyOutput j : lobby.joueurs()) {
            GetLobbyResponse.HerosDeJoueurResponse heros = null;

            if (j.heros() != null) {
                heros = new GetLobbyResponse.HerosDeJoueurResponse(j.heros().id(), j.heros().nom());
            }

            listeJoueurs.add(new GetLobbyResponse.JoueurDansLobbyResponse(j.idJoueur(), j.pseudonyme(), heros));
        }

        return new GetLobbyResponse(
                lobby.id(),
                lobby.etat(),
                lobby.idHote(),
                listeJoueurs,
                lobby.placesDisponibles()
        );
    }
}
