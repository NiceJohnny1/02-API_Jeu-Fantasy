package Lobby.domain;

import java.util.List;

public interface LobbyRepository {
    void save(Lobby lobby);

    List<Lobby> fetchByIdJoueurDansLobbysOuverts(IdJoueur idJoueur);
}
