package Lobby.domain.Exception;

public class PseudonymeJoueurInvalideException extends JoueurDansLobbyException {
    public PseudonymeJoueurInvalideException() {
        this("Le pseudonyme d'un joueur du lobby est invalide");
    }

    private PseudonymeJoueurInvalideException(String message) {
        super(message);
    }

    public static PseudonymeJoueurInvalideException pseudonymeEstNul() {
        return new PseudonymeJoueurInvalideException("Le pseudonyme d'un joueur du lobby est nul");
    }

    public static PseudonymeJoueurInvalideException pseudonymeEstVide() {
        return new PseudonymeJoueurInvalideException("Le pseudonyme d'un joueur du lobby est vide");
    }
}
