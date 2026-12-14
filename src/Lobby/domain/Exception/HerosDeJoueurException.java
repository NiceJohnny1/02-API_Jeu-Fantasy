package Lobby.domain.Exception;

public abstract class HerosDeJoueurException extends LobbyException {
    public HerosDeJoueurException() {
        this("Héros de joueur invalide");
    }

    public HerosDeJoueurException(String message) {
        super(message);
    }
}
