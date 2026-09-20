package Personnage.TypesCaracteristique;

import Personnage.Caracteristique;
import Personnage.Espece;

public class Sagesse extends Caracteristique {
    private static final int IdCaracteristique = 4;
    private static final String nom = "Sagesse";

    public Sagesse() {
        super(IdCaracteristique, nom);
    }

    public Sagesse(int valeur, Espece espece) {
        super(IdCaracteristique, nom, valeur, espece);
    }
}
