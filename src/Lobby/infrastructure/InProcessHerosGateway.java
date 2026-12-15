package Lobby.infrastructure;

import Lobby.domain.*;
import Personnage.application.GetHerosInfosUseCase;
import Personnage.application.HerosInfosOutput;
import Personnage.application.getHerosInfosQuery;

public class InProcessHerosGateway implements HerosGateway {

    private final GetHerosInfosUseCase getHerosInfosUseCase;

    public InProcessHerosGateway(GetHerosInfosUseCase getHerosInfosUseCase) {
        this.getHerosInfosUseCase = getHerosInfosUseCase;
    }

    @Override
    public HerosDeJoueur fetchById(IdHeros idHeros) {
        HerosInfosOutput infos = getHerosInfosUseCase.execute(new getHerosInfosQuery(idHeros.valeur()));

        return new HerosDeJoueur(
                new IdJoueur(infos.idJoueur()),
                idHeros,
                new NomHeros(infos.nom())
        );
    }
}
