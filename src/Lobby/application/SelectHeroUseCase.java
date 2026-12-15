package Lobby.application;

import Lobby.domain.*;
import Lobby.domain.Exception.HerosDejaDansPartieException;
import Lobby.domain.Exception.SelectionAutreJoueurException;

import java.util.List;

public class SelectHeroUseCase {
    private final LobbyRepository lobbyRepository;
    private final HerosGateway herosGateway;
    private final LobbyOutputMapper outputMapper;

    public SelectHeroUseCase(
            LobbyRepository lobbyRepository,
            HerosGateway herosGateway,
            LobbyOutputMapper outputMapper) {
        this.lobbyRepository = lobbyRepository;
        this.herosGateway = herosGateway;
        this.outputMapper = outputMapper;
    }

    public LobbyOutput execute(SelectHeroCommand command) {
        if (!command.idJoueurInitiateur().equals(command.idJoueurReceveur())) {
            throw new SelectionAutreJoueurException();
        }

        JoueurDansLobby joueur = new JoueurDansLobby(
                new IdJoueur(command.idJoueurInitiateur()),
                new PseudonymeJoueur(command.pseudonymeJoueur()),
                null
        );

        Lobby lobby = lobbyRepository.fetchById(new IdLobby(command.idLobby()));

        IdHeros idHeros = new IdHeros(command.idHeros());

        HerosDeJoueur heros = herosGateway.fetchById(idHeros);

        List<Lobby> lobbysDemarresHeros = lobbyRepository.fetchByIdHerosDansLobbysDemarres(idHeros);

        if (!lobbysDemarresHeros.isEmpty()) {
            throw new HerosDejaDansPartieException(idHeros);
        }

        lobby.assignerHerosAJoueur(joueur, heros);

        lobbyRepository.save(lobby);

        return outputMapper.toOutput(lobby);
    }
}
