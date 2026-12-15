package Lobby.domain.Exception;

public class SelectionAutreJoueurException extends JoueurDansLobbyException {
    public SelectionAutreJoueurException() {
        super("Un joueur essaie de sélectionner le héros d'un autre joueur");
    }
}
