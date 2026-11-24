package Lobby.domain;

public class HerosDeJoueur {
    private IdHeros id;
    private NomHeros nom;

    public HerosDeJoueur(IdHeros id, NomHeros nom) {
        this.id = id;
        this.nom = nom;
    }

    public String getId() {
        return this.id.getId();
    }

    public String getNom() {
        return this.nom.getNom();
    }
}
