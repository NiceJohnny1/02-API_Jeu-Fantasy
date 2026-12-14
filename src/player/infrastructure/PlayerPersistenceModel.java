package player.infrastructure;

public record PlayerPersistenceModel(
        java.util.UUID playerId,
        String email,
        String pseudonyme,
        String motDePasse) { }
