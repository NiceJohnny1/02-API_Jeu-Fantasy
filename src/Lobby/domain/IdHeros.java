package Lobby.domain;

import Lobby.domain.Exception.IdHerosInvalideException;

public record IdHeros(String valeur) {
    public IdHeros {
        if (valeur == null) {
            throw IdHerosInvalideException.idEstNul();
        }

        if (valeur.isBlank()) {
            throw IdHerosInvalideException.idEstVide();
        }
    }
}
