package Lobby.application;

import Lobby.domain.JoueurDansLobby;
import Lobby.domain.Lobby;

import java.util.ArrayList;
import java.util.List;

public class LobbyOutputMapper {
    public LobbyOutput toOutput(Lobby lobby) {
        List<JoueurDansLobbyOutput> listeJoueurs = new ArrayList<>();

        for (JoueurDansLobby j : lobby.getListeJoueurs()) {
            HerosDeJoueurOutput heros = null;

            if (j.getHeros() != null) {
                heros = new HerosDeJoueurOutput(j.getHeros().getId().valeur(), j.getHeros().getNom().valeur());
            }

            listeJoueurs.add(new JoueurDansLobbyOutput(j.getId().valeur(), j.getPseudonyme().valeur(), heros));
        }

        return new LobbyOutput(
                lobby.getId().valeur(),
                lobby.getEtat().name(),
                lobby.getIdJoueurHote().valeur(),
                listeJoueurs,
                lobby.getAvalaibleSeats()
        );
    }
}
