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

    public IdJoueur getId() {
        return this.id;
    }

    public PseudonymeJoueur getPseudonyme() {
        return this.pseudonyme;
    }

    // Utiliser une méthode pour chaque attributs à la place d'une méthode pour le héros lui-même ?
    public HerosDeJoueur getHeros() {
        return herosSelectionne;
    }

    public void assignerHeros(HerosDeJoueur heros) {
        this.herosSelectionne = heros;
    }

    @Override
    public boolean equals(Object autre) {
        return autre instanceof JoueurDansLobby joueur && id.equals(joueur.getId());
    }

    @Override
    public int hashCode() {
        return id.hashCode();
    }
}
