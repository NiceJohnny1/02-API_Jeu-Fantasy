package Lobby.domain;

public class JoueurDansLobby {
    private IdJoueur id;
    private PseudonymeJoueur pseudonyme;
    private HerosDeJoueur herosSelectionne;

    public JoueurDansLobby(IdJoueur id, PseudonymeJoueur pseudonyme, HerosDeJoueur herosSelectionne) {
        this.id = id;
        this.pseudonyme = pseudonyme;
        this.herosSelectionne = herosSelectionne;
    }

    public String getId() {
        return this.id.getId();
    }

    public String getPseudonyme() {
        return this.pseudonyme.getPseudonyme();
    }

    // Utiliser une méthode pour chaque attributs à la place d'une méthode pour le héros lui-même ?
    public HerosDeJoueur getHeros() {
        return herosSelectionne;
    }
}
