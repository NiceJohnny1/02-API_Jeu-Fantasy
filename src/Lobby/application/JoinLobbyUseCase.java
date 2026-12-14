package Lobby.application;

import Lobby.domain.*;
import Lobby.domain.Exception.JoueurDejaDansAutreLobbyException;

import java.util.List;

public class JoinLobbyUseCase {
    private final LobbyRepository lobbyRepository;
    private final LobbyOutputMapper outputMapper;

    public JoinLobbyUseCase(
            LobbyRepository lobbyRepository,
            LobbyOutputMapper outputMapper) {
        this.lobbyRepository = lobbyRepository;
        this.outputMapper = outputMapper;
    }

    public LobbyOutput execute(JoinLobbyCommand command) {
        IdJoueur idJoueur = new IdJoueur(command.idJoueur());

        Lobby lobby = lobbyRepository.fetchById(new IdLobby(command.idLobby()));

        lobby.ajouterJoueur(new JoueurDansLobby(
                idJoueur,
                new PseudonymeJoueur(command.pseudonymeJoueur()),
                null
        ));

        List<Lobby> lobbysJoueur = lobbyRepository.fetchByIdJoueurDansLobbys(idJoueur);

        if (!lobbysJoueur.isEmpty()) {
            throw new JoueurDejaDansAutreLobbyException(idJoueur);
        }

        lobbyRepository.save(lobby);

        return outputMapper.toOutput(lobby);
    }
}
