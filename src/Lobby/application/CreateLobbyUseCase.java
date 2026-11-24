package Lobby.application;

import Lobby.domain.*;

import java.util.ArrayList;
import java.util.Collection;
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

        HerosDeJoueur herosDeJoueurHote = herosGateway.fetchById(new IdHeros(command.getIdHeros));

        JoueurDansLobby joueurHote = new JoueurDansLobby(
                new IdJoueur(command.getIdJoueurHote),
                new PseudonymeJoueur(command.getPseudonymeJoueurHote),
                herosDeJoueurHote
        );

        Lobby lobby = new Lobby(
                new IdLobby(),
                EtatsLobby.OPEN,
                new ArrayList<>(List.of(joueurHote))
        );

        lobbyRepository.save(lobby);

        return outputMapper.toOutput(lobby);
    }
}
