package Lobby.domain;

import Lobby.Exception.PseudonymeJoueurInvalideException;

public class PseudonymeJoueur {
    public String pseudonyme;

    public PseudonymeJoueur(String pseudonyme) {
        if (pseudonyme == null) {
            throw PseudonymeJoueurInvalideException.pseudonymeEstNul();
        }

        if (pseudonyme.isBlank()) {
            throw PseudonymeJoueurInvalideException.pseudonymeEstVide();
        }

        this.pseudonyme = pseudonyme;
    }

    public String getPseudonyme() {
        return this.pseudonyme;
    }
}
