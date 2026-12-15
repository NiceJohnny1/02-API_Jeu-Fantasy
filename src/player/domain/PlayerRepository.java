package player.domain;

import java.util.Optional;

public interface PlayerRepository {
    void save(Player player);

    boolean isUsed(Email email, Pseudonyme pseudonyme);
    Optional<Player> findByEmail(Email email);
    Player fetchById(PlayerId id);
}
