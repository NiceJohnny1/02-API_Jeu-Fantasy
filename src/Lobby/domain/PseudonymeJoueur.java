package Lobby.domain;

import Lobby.domain.Exception.PseudonymeJoueurInvalideException;

public record PseudonymeJoueur(String valeur) {
    public PseudonymeJoueur {
        if (valeur == null) {
            throw PseudonymeJoueurInvalideException.pseudonymeEstNul();
        }

        if (valeur.isBlank()) {
            throw PseudonymeJoueurInvalideException.pseudonymeEstVide();
        }
    }
}
