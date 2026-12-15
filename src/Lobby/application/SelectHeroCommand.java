package Lobby.application;

public record SelectHeroCommand(
        String idJoueurInitiateur,
        String pseudonymeJoueur,
        String idLobby,
        String idJoueurReceveur,
        String idHeros
) {}
