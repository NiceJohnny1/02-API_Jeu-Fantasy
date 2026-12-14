package Lobby.application;

import Lobby.domain.*;
import Lobby.domain.Exception.JoueurDejaDansLobbyException;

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
        List<Lobby> lobbysJoueur = lobbyRepository.fetchByIdJoueurDansLobbys(new IdJoueur(command.idJoueurHote()));

        if (!lobbysJoueur.isEmpty()) {
            throw new JoueurDejaDansLobbyException("Un joueur est déjà membre d'un lobby");
        }

        JoueurDansLobby joueurHote = new JoueurDansLobby(
                new IdJoueur(command.idJoueurHote()),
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
