package Personnage.TypesCaracteristique;

import Personnage.Caracteristique;
import Personnage.Espece;

public class Force extends Caracteristique {
    private static final int IdCaracteristique = 0;
    private static final String nom = "Force";

    public Force() {
        super(IdCaracteristique, nom);
    }

    public Force(int valeur, Espece espece) {
        super(IdCaracteristique, nom, valeur, espece);
    }
}
