package Lobby.application;

import Lobby.domain.*;
import Lobby.domain.Exception.JoueurDejaDansAutreLobbyException;

import java.util.ArrayList;
import java.util.List;

public class CreateLobbyUseCase {
    private final LobbyRepository lobbyRepository;
    private final LobbyOutputMapper outputMapper;

    public CreateLobbyUseCase(
            LobbyRepository lobbyRepository,
            LobbyOutputMapper outputMapper) {
        this.lobbyRepository = lobbyRepository;
        this.outputMapper = outputMapper;
    }

    public LobbyOutput execute(CreateLobbyCommand command) {
        IdJoueur idJoueurHote = new IdJoueur(command.idJoueurHote());

        List<Lobby> lobbysJoueur = lobbyRepository.fetchByIdJoueurDansLobbys(idJoueurHote);

        if (!lobbysJoueur.isEmpty()) {
            throw new JoueurDejaDansAutreLobbyException(idJoueurHote);
        }

        JoueurDansLobby joueurHote = new JoueurDansLobby(
                idJoueurHote,
                new PseudonymeJoueur(command.pseudonymeJoueurHote()),
                null
        );

        Lobby lobby = new Lobby(
                IdLobby.generer(),
                EtatsLobby.OPEN,
                new ArrayList<>(List.of(joueurHote))
        );

        lobbyRepository.save(lobby);

        return outputMapper.toOutput(lobby);
    }
}
