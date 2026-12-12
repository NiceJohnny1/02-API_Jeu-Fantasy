package Lobby.application;

public record CreateLobbyCommand(
   String idHeros,
   String idJoueurHote,
   String pseudonymeJoueurHote
) {}
