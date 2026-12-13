package Lobby.application;

import Lobby.domain.HerosDeJoueur;

public class HerosDeJoueurOutputMapper {
    public HerosDeJoueurOutput toOutput(HerosDeJoueur heros) {
        if (heros == null) {
            return null;
        }

        return new HerosDeJoueurOutput(
                heros.getId().valeur(),
                heros.getNom().valeur()
        );
    }
}
