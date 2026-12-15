package config;

import Lobby.LobbyInstaller;
import Personnage.HerosInstaller;
import org.glassfish.jersey.server.ResourceConfig;
import org.glassfish.jersey.server.ServerProperties;

public final class ApplicationContext {

    private ApplicationContext() {}

    public static ResourceConfig createResourceConfig() {
        ResourceConfig resourceConfig =
                new ResourceConfig().property(ServerProperties.BV_SEND_ERROR_IN_RESPONSE, true);

        HerosInstaller herosInstaller = new HerosInstaller();
        herosInstaller.install(resourceConfig);

        new LobbyInstaller(herosInstaller.getHerosInfosUseCase()).install(resourceConfig);

        return resourceConfig;
    }
}
