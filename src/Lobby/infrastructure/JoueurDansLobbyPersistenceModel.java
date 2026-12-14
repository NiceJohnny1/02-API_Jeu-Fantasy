package Lobby.infrastructure;

public record JoueurDansLobbyPersistenceModel(
        String id,
        String pseudonyme,
        HerosDeJoueurPersistenceModel heros
) {}
