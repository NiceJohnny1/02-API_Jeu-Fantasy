package Lobby.application;

import java.util.List;

public record LobbyOutput(
        String id,
        String etat,
        String idHote,
        List<JoueurDansLobbyOutput> joueurs,
        int placesDisponibles
) {}
