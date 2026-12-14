package Lobby.domain;

import Lobby.domain.Exception.JoueurDejaDansLobbyException;
import Lobby.domain.Exception.LobbyPleinException;
import Lobby.domain.Exception.PartieDejaLanceeException;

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

    public IdLobby getId() {
        return id;
    }

    public EtatsLobby getEtat() {
        return etat;
    }

    public IdJoueur getIdJoueurHote() {
        final int INDEX_PREMIER_JOUEUR = 1;

        return listeJoueurs.get(INDEX_PREMIER_JOUEUR).getId();
    }

    public List<JoueurDansLobby> getListeJoueurs() {
        return List.copyOf(listeJoueurs);
    }

    public int getAvalaibleSeats() {
        return MAX_JOUEURS_POSSIBLES - listeJoueurs.size();
    }

    public void ajouterJoueur(JoueurDansLobby joueur) {
        if (!etat.equals(EtatsLobby.OPEN)) {
            throw new PartieDejaLanceeException(id);
        }

        if (listeJoueurs.contains(joueur)) {
            throw new JoueurDejaDansLobbyException(joueur.getId(), id);
        }

        if (getAvalaibleSeats() == 0) {
            throw new LobbyPleinException(joueur.getId(), id);
        }

        listeJoueurs.add(joueur);
    }

    @Override
    public boolean equals(Object autre) {
        return autre instanceof Lobby lobby && id.equals(lobby.getId());
    }

    @Override
    public int hashCode() {
        return id.hashCode();
    }
}
