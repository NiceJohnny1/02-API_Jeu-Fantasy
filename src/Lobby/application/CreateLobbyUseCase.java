package Lobby.application;

import Lobby.domain.*;

import java.util.ArrayList;
import java.util.List;

public class CreateLobbyUseCase {
    private final HerosGateway herosGateway;
    private final LobbyRepository lobbyRepository;
    private final LobbyOutputMapper outputMapper;

    public CreateLobbyUseCase(
            HerosGateway herosGateway,
            LobbyRepository lobbyRepository,
            LobbyOutputMapper outputMapper) {
        this.herosGateway = herosGateway;
        this.lobbyRepository = lobbyRepository;
        this.outputMapper = outputMapper;
    }

    public LobbyOutput execute(CreateLobbyCommand command) {
        HerosDeJoueur herosDeJoueurHote = herosGateway.fetchById(new IdHeros(command.idHeros()));

        JoueurDansLobby joueurHote = new JoueurDansLobby(
                new IdJoueur(command.idJoueurHote()),
                new PseudonymeJoueur(command.pseudonymeJoueurHote()),
                herosDeJoueurHote
        );

        Lobby lobby = new Lobby(
                IdLobby.generer(),
                EtatsLobby.OPEN,
                new ArrayList<>(List.of(joueurHote)),
                lobbyRepository
        );

        lobbyRepository.save(lobby);

        return outputMapper.toOutput(lobby);
    }
}
