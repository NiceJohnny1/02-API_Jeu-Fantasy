package player.infrastructure;

import player.domain.*;
import player.domain.exception.PlayerNotFoundException;

import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;

public class InMemoryPlayerRepository implements PlayerRepository {
    private final Map<String, PlayerPersistenceModel> players = new ConcurrentHashMap<>();
    private final PlayerPersistenceMapper persistenceMapper;

    public InMemoryPlayerRepository(PlayerPersistenceMapper persistenceMapper) {
        this.persistenceMapper = persistenceMapper;
    }


    @Override
    public void save(Player player) {
        PlayerPersistenceModel model = persistenceMapper.toPersistence(player);
        players.put(String.valueOf(model.playerId()), model);

    }

    @Override
    public boolean isUsed(Email email, Pseudonyme pseudonyme) {
        Objects.requireNonNull(email, "email must not be null");
        Objects.requireNonNull(pseudonyme, "pseudonyme must not be null");

        return players.values().stream().anyMatch(model ->
                email.getValue().equalsIgnoreCase(model.email())
                        || pseudonyme.getValue().equals(model.pseudonyme())
        );
    }

    @Override
    public Player fetchById(PlayerId id){
        PlayerPersistenceModel model = players.get(id.toString());
        if (model == null){
            throw new PlayerNotFoundException(id + "pas trouvé");
        }
    return persistenceMapper.toDomain(model);
    }
}
