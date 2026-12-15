package Lobby.application;

public record JoueurDansLobbyOutput(
        String idJoueur,
        String pseudonyme,
        HerosDeJoueurOutput heros
) {}
