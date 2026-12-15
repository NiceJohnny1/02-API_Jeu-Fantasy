package player.infrastructure;

import player.domain.*;
import player.domain.exception.PlayerNotFoundException;

import java.util.Map;
import java.util.Objects;
import java.util.Optional;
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
        Objects.requireNonNull(email, "email ne peut pas être null");
        Objects.requireNonNull(pseudonyme, "pseudonyme ne peut pas être null");

        return players.values().stream().anyMatch(model ->
                email.getValue().equalsIgnoreCase(model.email())
                        || pseudonyme.getValue().equals(model.pseudonyme())
        );
    }

    @Override
    public Optional<Player> findByEmail(Email email) {
        Objects.requireNonNull(email, "email ne peut pas être null");

        return players.values().stream()
                .filter(model -> email.getValue().equalsIgnoreCase(model.email()))
                .findFirst()
                .map(persistenceMapper::toDomain);
    }

    @Override
    public Player fetchById(PlayerId id){
        PlayerPersistenceModel model = players.get(id.getValue().toString());
        if (model == null){
            throw new PlayerNotFoundException(id + "pas trouvé");
        }
    return persistenceMapper.toDomain(model);
    }
}
