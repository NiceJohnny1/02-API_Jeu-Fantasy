package Lobby.domain;

public class HerosDeJoueur {
    private IdJoueur idJoueur;
    private IdHeros id;
    private NomHeros nom;

    public HerosDeJoueur(IdJoueur idJoueur, IdHeros id, NomHeros nom) {
        this.idJoueur = idJoueur;
        this.id = id;
        this.nom = nom;
    }

    public IdJoueur getIdJoueur() {
        return this.idJoueur;
    }

    public IdHeros getId() {
        return this.id;
    }

    public NomHeros getNom() {
        return this.nom;
    }

    @Override
    public boolean equals(Object autre) {
        return autre instanceof HerosDeJoueur heros && id.equals(heros.getId());
    }

    @Override
    public int hashCode() {
        return id.hashCode();
    }
}
