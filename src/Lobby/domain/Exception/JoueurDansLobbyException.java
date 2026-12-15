package Lobby.domain.Exception;

public abstract class JoueurDansLobbyException extends LobbyException {
    public JoueurDansLobbyException() {
        this("Joueur dans lobby invalide");
    }

    public JoueurDansLobbyException(String message) {
        super(message);
    }
}
