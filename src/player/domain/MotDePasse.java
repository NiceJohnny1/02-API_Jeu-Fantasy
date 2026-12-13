package player.domain;

import player.domain.exception.MotDePasseException;

import java.util.Objects;

public final class MotDePasse {
    private static final int LONGUEUR_MINIMALE = 8;
    String value;

    public MotDePasse(String mdp){
        if (mdp.length() < LONGUEUR_MINIMALE){
            throw MotDePasseException.InvalidCaracterLength();
        }

        value = mdp;
    }

    public String getValue() {
        return this.value;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof MotDePasse other)) return false;
        return Objects.equals(value, other.value);
    }

    @Override
    public int hashCode() {
        return Objects.hash(value);
    }
}
