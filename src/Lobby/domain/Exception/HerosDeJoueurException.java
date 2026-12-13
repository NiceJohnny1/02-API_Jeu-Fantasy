package Lobby.domain.Exception;

public abstract class HerosDeJoueurException extends RuntimeException {
    public HerosDeJoueurException() {
        this("Héros de joueur invalide");
    }

    public HerosDeJoueurException(String message) {
        super(message);
    }
}
