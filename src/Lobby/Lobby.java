package Lobby;

import java.util.ArrayList;
import java.util.List;

public class Lobby {
    private IdLobby id;
    private EtatsLobby etat;
    private IdJoueur idJoueurHote; // à remplacer par méthode fait sur la liste des joueurs
    private ArrayList<JoueurDansLobby> listeJoueurs;

    public Lobby(IdLobby id, EtatsLobby etat, IdJoueur idJoueurHote, ArrayList<JoueurDansLobby> listeJoueurs) {
        this.id = id;
        this.etat = etat;
        this.idJoueurHote = idJoueurHote;
        this.listeJoueurs = listeJoueurs;
    }

    public String getId() {
        return id.getId();
    }

    public String getEtat() {
        return etat.name();
    }

    public String getIdJoueurHote() {
        return idJoueurHote.getId();
    }

    public List<JoueurDansLobby> getListeJoueurs() {
        return List.copyOf(listeJoueurs);
    }
}
