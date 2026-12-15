package Lobby.domain;

import java.util.List;

public interface LobbyRepository {
    void save(Lobby lobby);

    Lobby fetchById(IdLobby idLobby);

    List<Lobby> fetchByIdJoueurDansLobbys(IdJoueur idJoueur);

    List<Lobby> fetchByIdHerosDansLobbysDemarres(IdHeros idHeros);
}
