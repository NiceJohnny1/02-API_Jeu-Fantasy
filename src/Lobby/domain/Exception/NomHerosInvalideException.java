package Lobby.domain.Exception;

public class NomHerosInvalideException extends HerosDeJoueurException {
    public NomHerosInvalideException() {
        this("Le nom du héros d'un joueur du lobby est invalide");
    }

    private NomHerosInvalideException(String message) {
        super(message);
    }

    public static NomHerosInvalideException nomEstNul() {
        return new NomHerosInvalideException("Le nom du héros d'un joueur du lobby est nul");
    }

    public static NomHerosInvalideException nomEstVide() {
        return new NomHerosInvalideException("Le nom du héros d'un joueur du lobby est vide");
    }
}
