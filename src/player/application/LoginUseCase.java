package player.application;

import player.domain.Email;
import player.domain.Player;
import player.domain.PlayerRepository;
import player.domain.exception.EmailException;

import java.util.Map;
import java.util.Objects;
import java.util.UUID;

public class LoginUseCase {
    private final PlayerRepository playerRepository;
    private final Map<String, String> sessions;

    public LoginUseCase(PlayerRepository playerRepository,
                        Map<String, String> sessions) {
        this.playerRepository = Objects.requireNonNull(playerRepository);
        this.sessions = Objects.requireNonNull(sessions);
    }

    public SessionOutput execute(LoginCommand command) {
        if (command == null
                || command.email() == null || command.email().isBlank()
                || command.password() == null || command.password().isBlank()) {
            throw new IllegalArgumentException("INVALID_REQUEST");
        }

        Email email;
        try {
            email = new Email(command.email());
        } catch (EmailException e) {
            throw new SecurityException("INVALID_CREDENTIALS");
        }

        Player player = playerRepository.findByEmail(email)
                .orElseThrow(() -> new SecurityException("INVALID_CREDENTIALS"));

        if (!player.getMotDePasse().getValue().equals(command.password())) {
            throw new SecurityException("INVALID_CREDENTIALS");
        }

        String playerId = player.getId().getValue().toString();
        String token = UUID.randomUUID().toString();
        sessions.put(token, playerId);

        return new SessionOutput(playerId, token);
    }
}