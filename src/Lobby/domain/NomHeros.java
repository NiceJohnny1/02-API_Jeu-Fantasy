package Lobby.domain;

import Lobby.domain.Exception.NomHerosInvalideException;

public record NomHeros(String valeur) {
    public NomHeros {
        if (valeur == null) {
            throw NomHerosInvalideException.nomEstNul();
        }

        if (valeur.isBlank()) {
            throw NomHerosInvalideException.nomEstVide();
        }
    }
}
