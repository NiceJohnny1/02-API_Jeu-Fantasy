package Lobby.domain.Exception;

import Lobby.domain.IdJoueur;
import Lobby.domain.IdLobby;

public class LobbyPleinException extends LobbyException {
    public LobbyPleinException(IdJoueur idJoueur, IdLobby idLobby) {
        super("Le lobby " + idLobby.valeur() + " que le joueur " + idJoueur.valeur() + " voulait rejoindre est plein");
    }
}
