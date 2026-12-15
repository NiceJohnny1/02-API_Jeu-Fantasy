package Lobby.domain.Exception;

import Lobby.domain.IdLobby;

public class LobbyIntrouvableException extends LobbyException {
    public LobbyIntrouvableException(IdLobby idLobby) {
        super("Le lobby " + idLobby.valeur() + " est introuvable");
    }
}
