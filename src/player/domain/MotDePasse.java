package player.domain;

import player.domain.exception.MotDePasseException;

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
}
