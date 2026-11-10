package player.api;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import player.application.CreateAccountUseCase;
import player.application.CreateAccountUseCaseCommand;

import java.net.URI;

@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)

public class PlayerController {
    private final CreateAccountUseCase createAccountUseCase;

    public PlayerController(CreateAccountUseCase createAccountUseCase){
        this.createAccountUseCase = createAccountUseCase;
    }

    @POST
    @Path("/players")
    public Response createCompte(@Valid @NotNull CreatePlayerRequest request) {
        CreateAccountUseCaseCommand command = new PlayerApiMapper().toCommand(request);

        String id = createAccountUseCase.execute(command);
        URI location = uriInfo.getAbsoluteBuilder()
                .path(id)
                .build();

        return Response.created(location).build();
    }
}
