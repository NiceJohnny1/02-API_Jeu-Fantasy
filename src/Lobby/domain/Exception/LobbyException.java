package Lobby.domain.Exception;

public abstract class LobbyException extends RuntimeException {
    public LobbyException(String message) {
        super(message);
    }
}
