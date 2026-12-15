package Lobby.application;

public record JoinLobbyCommand(
        String idJoueur,
        String pseudonymeJoueur,
        String idLobby
) {}
