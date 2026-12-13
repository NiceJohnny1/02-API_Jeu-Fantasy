package Lobby.application;

import Lobby.domain.JoueurDansLobby;
import Lobby.domain.Lobby;

import java.util.ArrayList;
import java.util.List;

public class LobbyOutputMapper {
    private final JoueurDansLobbyOutpuMapper joueurMapper = new JoueurDansLobbyOutpuMapper();

    public LobbyOutput toOutput(Lobby lobby) {
        List<JoueurDansLobbyOutput> listeJoueurs = new ArrayList<>();

        for (JoueurDansLobby j : lobby.getListeJoueurs()) {
            listeJoueurs.add(joueurMapper.toOutput(j));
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
