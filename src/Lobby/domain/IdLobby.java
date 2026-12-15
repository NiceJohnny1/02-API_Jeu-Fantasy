package Lobby.domain;

import java.util.Objects;
import java.util.UUID;

public record IdLobby(String valeur) {
    public IdLobby {
        Objects.requireNonNull(valeur);
    }

    public static IdLobby generer() {
        return new IdLobby(UUID.randomUUID().toString());
    }
}
