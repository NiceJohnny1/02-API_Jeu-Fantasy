package Lobby.domain.Exception;

public class IdHerosInvalideException extends HerosDeJoueurException {
    public IdHerosInvalideException() {
        this("L'id du héros d'un joueur du lobby est invalide");
    }

    private IdHerosInvalideException(String message) {
        super(message);
    }

    public static IdHerosInvalideException idEstNul() {
        return new IdHerosInvalideException("L'id du héros d'un joueur du lobby est nul");
    }

    public static IdHerosInvalideException idEstVide() {
        return new IdHerosInvalideException("L'id du héros d'un joueur du lobby est vide");
    }
}
