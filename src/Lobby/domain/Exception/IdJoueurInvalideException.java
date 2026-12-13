package Lobby.domain.Exception;

public class IdJoueurInvalideException extends JoueurDansLobbyException {
    public IdJoueurInvalideException() {
        this("L'id d'un joueur du lobby est invalide");
    }

    private IdJoueurInvalideException(String message) {
        super(message);
    }

    public static IdJoueurInvalideException idEstNul() {
        return new IdJoueurInvalideException("L'id d'un joueur du lobby est nul");
    }

    public static IdJoueurInvalideException idEstVide() {
        return new IdJoueurInvalideException("L'id d'un joueur du lobby est vide");
    }
}
