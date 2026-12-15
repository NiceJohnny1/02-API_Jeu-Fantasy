package Lobby.infrastructure;

import java.util.Map;

public record LobbyPersistenceModel(
    String id,
    String etat,
    Map<String, JoueurDansLobbyPersistenceModel> listeJoueurs
) {}
