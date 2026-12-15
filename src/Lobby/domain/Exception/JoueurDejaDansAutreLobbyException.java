package Lobby.domain.Exception;

import Lobby.domain.IdJoueur;

public class JoueurDejaDansAutreLobbyException extends JoueurDansLobbyException {
    public JoueurDejaDansAutreLobbyException(IdJoueur idJoueur) {
        super("Le joueur " + idJoueur.valeur() + " est déjà membre d'un autre lobby");
    }
}
