package player.api;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public class CreatePlayerRequest {

    @NotBlank(message = "Un pseudonyme est obligatoire.")
    @Pattern(
            regexp = "^[A-Za-z0-9_]{3,20}$",
            message = "Le pseudonyme doit contenir de 3 à 20 caractères : lettres, chiffres ou tiret bas"
    )
    public String pseudonyme;

    @NotBlank(message = "L'adresse couriel est obligatoire")
    @Pattern(
            regexp = "^(?i)[A-Z0-9._%+-]+@[A-Z0-9.-]+\\.[A-Z]{2,6}$",
            message = "L'adresse couriel n'est pas valide"
    )
    public String email;

    @NotBlank(message = "Un mot de passe est obligatoire")
    @Pattern(
            regexp = "^[A-Za-z0-9_]{8,}$",
            message = "Le mot de passe doit dépasser 8 caractères"
    )
    public String motDePasse;
}
