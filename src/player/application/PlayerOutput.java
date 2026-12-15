package player.application;

public record PlayerOutput(
        java.util.UUID playerId,
        String email,
        String pseudonyme,
        String motDePasse) { }
