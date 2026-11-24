package Lobby.domain;

import Lobby.Exception.NomHerosInvalideException;

public class NomHeros {
    public String nom;

    public NomHeros(String nom) {
        if (nom == null) {
            throw NomHerosInvalideException.nomEstNul();
        }

        if (nom.isBlank()) {
            throw NomHerosInvalideException.nomEstVide();
        }

        this.nom = nom;
    }

    public String getNom() {
        return this.nom;
    }
}
