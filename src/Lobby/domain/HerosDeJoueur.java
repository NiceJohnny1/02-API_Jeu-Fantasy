package Lobby.domain;

public class HerosDeJoueur {
    private IdHeros id;
    private NomHeros nom;

    public HerosDeJoueur(IdHeros id, NomHeros nom) {
        this.id = id;
        this.nom = nom;
    }

    public IdHeros getId() {
        return this.id;
    }

    public NomHeros getNom() {
        return this.nom;
    }
}
