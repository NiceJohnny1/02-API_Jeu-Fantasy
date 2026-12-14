package player.domain;

public interface PlayerRepository {
    void save(Player player);

    boolean isUsed(Email email, Pseudonyme pseudonyme);

    Player fetchById(PlayerId id);
}
