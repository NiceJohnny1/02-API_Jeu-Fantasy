package config;

import Lobby.LobbyInstaller;
import org.glassfish.jersey.server.ResourceConfig;
import org.glassfish.jersey.server.ServerProperties;

public final class ApplicationContext {

    private ApplicationContext() {}

    public static ResourceConfig createResourceConfig() {
        ResourceConfig resourceConfig =
                new ResourceConfig().property(ServerProperties.BV_SEND_ERROR_IN_RESPONSE, true);

        new LobbyInstaller().install(resourceConfig);

        /*
        HerosInstaller herosInstaller = new HerosInstaller();
        herosInstaller.install(resourceConfig);

        new ReservationInstaller(herosInstaller.getHerosScheduleUseCase())
                .install(resourceConfig);
         */

        return resourceConfig;
    }
}
