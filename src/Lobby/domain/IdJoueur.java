package Lobby.domain;

import Lobby.Exception.IdJoueurInvalideException;

public class IdJoueur {
    public String id;

    public IdJoueur(String id) {
        if (id == null) {
            throw IdJoueurInvalideException.idEstNul();
        }

        if (id.isBlank()) {
            throw IdJoueurInvalideException.idEstVide();
        }

        this.id = id;
    }

    public String getId() {
        return this.id;
    }
}
