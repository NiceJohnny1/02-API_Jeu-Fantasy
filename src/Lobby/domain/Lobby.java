package Lobby.domain;

import java.util.ArrayList;
import java.util.List;

public class Lobby {
    private IdLobby id;
    private EtatsLobby etat;
    private ArrayList<JoueurDansLobby> listeJoueurs;
    private static final int MAX_JOUEURS_POSSIBLES = 4;

    public Lobby(IdLobby id, EtatsLobby etat, ArrayList<JoueurDansLobby> listeJoueurs) {
        this.id = id;
        this.etat = etat;
        this.listeJoueurs = listeJoueurs;
    }

    public String getId() {
        return id.getId();
    }

    public String getEtat() {
        return etat.name();
    }

    public String getIdJoueurHote() {
        final int INDEX_PREMIER_JOUEUR = 1;

        return listeJoueurs.get(INDEX_PREMIER_JOUEUR);
    }

    public List<JoueurDansLobby> getListeJoueurs() {
        return List.copyOf(listeJoueurs);
    }

    public int getAvalaibleSeats() {
        return MAX_JOUEURS_POSSIBLES - listeJoueurs.size();
    }
}
