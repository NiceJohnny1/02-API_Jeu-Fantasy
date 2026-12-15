package Lobby.domain.Exception;

import Lobby.domain.IdJoueur;
import Lobby.domain.IdLobby;

public class JoueurPasMembreLobbyException extends JoueurDansLobbyException {
    public JoueurPasMembreLobbyException(IdJoueur idJoueur, IdLobby idLobby) {
        super("Le joueur " + idJoueur.valeur() + " n'est pas membre du lobby " + idLobby.valeur());
    }
}
