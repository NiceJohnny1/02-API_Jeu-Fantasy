package Lobby.domain;

import Lobby.Exception.IdHerosInvalideException;

public class IdHeros {
    public String id;

    public IdHeros(String id) {
        if (id == null) {
            throw IdHerosInvalideException.idEstNul();
        }

        if (id.isBlank()) {
            throw IdHerosInvalideException.idEstVide();
        }

        this.id = id;
    }

    public String getId() {
        return this.id;
    }
}
