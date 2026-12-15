package player.api;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.UriInfo;
import player.api.dto.LoginRequest;
import player.application.*;

import java.net.URI;

@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)

public class PlayerController {
    private final CreateAccountUseCase createAccountUseCase;
    private final LoginUseCase loginUseCase;

    @Context
    private UriInfo uriInfo;

    public PlayerController(CreateAccountUseCase createAccountUseCase, LoginUseCase loginUseCase){
        this.createAccountUseCase = createAccountUseCase;
        this.loginUseCase = loginUseCase;
    }

    @POST
    @Path("/players")
    public Response createCompte(@Valid @NotNull CreatePlayerRequest request) {
        CreateAccountUseCaseCommand command = new PlayerApiMapper().toCommand(request);

        String id = createAccountUseCase.execute(command);
        URI location = uriInfo.getAbsolutePathBuilder()
                .path(id)
                .build();

        return Response.created(location).build();
    }

    @POST
    @Path("/sessions")
    public Response login(LoginRequest request) {
        LoginCommand command = new LoginCommand(
                request != null ? request.email() : null,
                request != null ? request.password() : null
        );
        SessionOutput output = loginUseCase.execute(command);
        return Response.status(Response.Status.CREATED).entity(output).build();
    }
}
