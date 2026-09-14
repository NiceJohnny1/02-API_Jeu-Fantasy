package Personnage.TypesCaracteristique;

import Personnage.Caracteristique;
import Personnage.Espece;

public class Force extends Caracteristique {
    private int IdCaracteristique = 0;
    private String nom = "Force";

    public Force(int valeur, Espece espece) {
        super(valeur, espece);
    }
}
