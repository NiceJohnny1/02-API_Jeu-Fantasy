package Lobby.domain.Exception;

import Lobby.domain.IdHeros;

public class HerosDejaDansPartieException extends HerosDeJoueurException {
    public HerosDejaDansPartieException(IdHeros idHeros) {
        super("Le héros " + idHeros.valeur() + " est déjà dans une partie en cours");
    }
}
