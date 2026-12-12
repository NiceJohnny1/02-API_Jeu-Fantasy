package Lobby.domain;

import Lobby.domain.Exception.IdJoueurInvalideException;

public record IdJoueur(String valeur) {
    public IdJoueur {
        if (valeur == null) {
            throw IdJoueurInvalideException.idEstNul();
        }

        if (valeur.isBlank()) {
            throw IdJoueurInvalideException.idEstVide();
        }
    }
}
