package player.domain;

import java.util.Objects;
import java.util.UUID;

public final class PlayerId {
    private final UUID value;

    public PlayerId(UUID value) {
        this.value = Objects.requireNonNull(value, "Valeur ne doit pas être null");
    }

    public static PlayerId generate() {
        return new PlayerId(UUID.randomUUID());
    }

    public UUID getValue() {
        return value;
    }
}