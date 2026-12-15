package Personnage;

import Personnage.application.GetHerosInfosUseCase;
import org.glassfish.jersey.server.ResourceConfig;

public class HerosInstaller {
    private final GetHerosInfosUseCase getHerosInfosUseCase;

    public HerosInstaller() {
        this.getHerosInfosUseCase = new GetHerosInfosUseCase();
    }

    public void install(ResourceConfig resourceConfig) {

    }

    public GetHerosInfosUseCase getHerosInfosUseCase() {
        return getHerosInfosUseCase;
    }
}
