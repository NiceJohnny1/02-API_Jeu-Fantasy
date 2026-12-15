package Lobby.domain.Exception;

import Lobby.domain.IdJoueur;
import Lobby.domain.IdLobby;

public class JoueurDejaDansLobbyException extends JoueurDansLobbyException {
    public JoueurDejaDansLobbyException(IdJoueur idJoueur, IdLobby idLobby) {
        super("Le joueur " + idJoueur.valeur() + " est déjà membre du lobby " + idLobby.valeur());
    }
}
