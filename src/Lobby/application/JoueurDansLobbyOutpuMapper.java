package Lobby.application;

import Lobby.domain.JoueurDansLobby;

public class JoueurDansLobbyOutpuMapper {
    private final HerosDeJoueurOutputMapper herosMapper = new HerosDeJoueurOutputMapper();

    public JoueurDansLobbyOutput toOutput(JoueurDansLobby joueur) {
        return new JoueurDansLobbyOutput(
                joueur.getId().valeur(),
                joueur.getPseudonyme().valeur(),
                herosMapper.toOutput(joueur.getHeros())
        );
    }
}
