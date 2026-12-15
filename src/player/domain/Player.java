package player.domain;

import java.util.Objects;

public final class Player {
    private final PlayerId id;
    private final Pseudonyme pseudonyme;
    private final Email email;
    private final MotDePasse motDePasse;

    public Player(PlayerId id, Pseudonyme pseudonyme, Email email, MotDePasse motDePasse) {
        this.id = Objects.requireNonNull(id, "id ne doit pas être null");
        this.pseudonyme = Objects.requireNonNull(pseudonyme, "pseudonyme ne doit pas être null");
        this.email = Objects.requireNonNull(email, "email ne doit pas être null");
        this.motDePasse = Objects.requireNonNull(motDePasse, "motDePasse ne doit pas être null");
    }

    public PlayerId getId() {
        return id;
    }

    public Pseudonyme getPseudonyme() {
        return pseudonyme;
    }

    public Email getEmail() {
        return email;
    }

    public MotDePasse getMotDePasse() {
        return motDePasse;
    }
}