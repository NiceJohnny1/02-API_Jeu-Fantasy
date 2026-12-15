package Lobby.api.dto;

import java.util.List;

public record GetLobbyResponse(
        String id,
        String etat,
        String idHote,
        List<JoueurDansLobbyResponse> joueurs,
        int placesDisponibles
) {
    public record JoueurDansLobbyResponse(
            String id,
            String pseudonyme,
            HerosDeJoueurResponse heros
    ) {}

    public record HerosDeJoueurResponse(
            String id,
            String nom
    ) {}
}
