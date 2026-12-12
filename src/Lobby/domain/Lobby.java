package Lobby.domain;

import Lobby.domain.Exception.JoueurDejaDansLobbyException;

import java.util.ArrayList;
import java.util.List;

public class Lobby {
    private IdLobby id;
    private EtatsLobby etat;
    private ArrayList<JoueurDansLobby> listeJoueurs;
    private static final int MAX_JOUEURS_POSSIBLES = 4;

    public Lobby(IdLobby id, EtatsLobby etat, ArrayList<JoueurDansLobby> listeJoueurs, LobbyRepository lobbyRepository) {
        for (JoueurDansLobby j : listeJoueurs) {

            List<Lobby> lobbysJoueur = lobbyRepository.fetchByIdJoueurDansLobbys(j.getId());

            if (!lobbysJoueur.isEmpty()) {
                throw new JoueurDejaDansLobbyException("Un joueur est déjà membre d'un lobby");
            }
        }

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
}
