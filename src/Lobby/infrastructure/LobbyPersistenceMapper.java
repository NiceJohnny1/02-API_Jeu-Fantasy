package Lobby.infrastructure;

import Lobby.domain.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class LobbyPersistenceMapper {
    public LobbyPersistenceModel toPersistence(Lobby lobby) {
        Map<String, JoueurDansLobbyPersistenceModel> listeJoueurs = new HashMap<>();

        for (JoueurDansLobby j : lobby.getListeJoueurs()) {
            HerosDeJoueurPersistenceModel heros = null;

            if (j.getHeros() != null) {
                heros = new HerosDeJoueurPersistenceModel(j.getHeros().getId().valeur(), j.getHeros().getNom().valeur());
            }

            listeJoueurs.put(j.getId().valeur(), new JoueurDansLobbyPersistenceModel(j.getId().valeur(), j.getPseudonyme().valeur(), heros));
        }

        return new LobbyPersistenceModel(
                lobby.getId().valeur(),
                lobby.getEtat().name(),
                listeJoueurs
        );
    }

    public Lobby toDomain(LobbyPersistenceModel model) {
        ArrayList<JoueurDansLobby> listeJoueurs = new ArrayList<>();

        for (JoueurDansLobbyPersistenceModel j : model.listeJoueurs().values()) {
            HerosDeJoueur heros = null;

            if (j.heros() != null) {
                heros = new HerosDeJoueur(new IdHeros(j.heros().id()), new NomHeros(j.heros().nom()));
            }

            listeJoueurs.add(new JoueurDansLobby(new IdJoueur(j.id()), new PseudonymeJoueur(j.pseudonyme()), heros));
        }

        return new Lobby(
                new IdLobby(model.id()),
                EtatsLobby.valueOf(model.etat()),
                listeJoueurs
        );
    }
}
