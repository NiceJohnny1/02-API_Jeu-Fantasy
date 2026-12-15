package Lobby.infrastructure;

import Lobby.domain.*;
import Lobby.domain.Exception.LobbyIntrouvableException;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class InMemoryLobbyRepository implements LobbyRepository {
    private final Map<String, LobbyPersistenceModel> lobbys = new ConcurrentHashMap<>();

    private final LobbyPersistenceMapper persistenceMapper;

    public InMemoryLobbyRepository(LobbyPersistenceMapper persistenceMapper) {
        this.persistenceMapper = persistenceMapper;
    }

    @Override
    public void save(Lobby lobby) {
        LobbyPersistenceModel model = persistenceMapper.toPersistence(lobby);

        lobbys.put(model.id(), model);
    }

    @Override
    public Lobby fetchById(IdLobby idLobby) {
        LobbyPersistenceModel model = lobbys.get(idLobby.valeur());

        if (model == null) {
            throw new LobbyIntrouvableException(idLobby);
        }

        return persistenceMapper.toDomain(model);
    }

    @Override
    public List<Lobby> fetchByIdJoueurDansLobbys(IdJoueur idJoueur) {
        List<Lobby> lobbysAvecJoueur = new ArrayList<>();

        for (LobbyPersistenceModel m : lobbys.values()) {
            if (m.listeJoueurs().containsKey(idJoueur.valeur())) {
                lobbysAvecJoueur.add(persistenceMapper.toDomain(m));
            }
        }

        return lobbysAvecJoueur;
    }

    @Override
    public List<Lobby> fetchByIdHerosDansLobbysDemarres(IdHeros idHeros) {
        List<Lobby> lobbysAvecHeros = new ArrayList<>();

        for (LobbyPersistenceModel m : lobbys.values()) {
            if (!m.etat().equals(EtatsLobby.OPEN.name())) {
                for (JoueurDansLobbyPersistenceModel mj : m.listeJoueurs().values()) {
                    if (mj.heros().id().equals(idHeros.valeur())) {
                        lobbysAvecHeros.add(persistenceMapper.toDomain(m));
                    }
                }
            }
        }

        return lobbysAvecHeros;
    }
}
