package Lobby.domain.Exception;

import Lobby.domain.IdLobby;

public class PartieDejaLanceeException extends LobbyException {
    public PartieDejaLanceeException(IdLobby idLobby) {
        super("La partie du lobby " + idLobby.valeur() + " est déjà commencée");
    }
}
