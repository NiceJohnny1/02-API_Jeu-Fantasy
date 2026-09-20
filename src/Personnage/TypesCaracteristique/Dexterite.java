package Personnage.TypesCaracteristique;

import Personnage.Caracteristique;
import Personnage.Espece;

public class Dexterite extends Caracteristique {
    private static final int IdCaracteristique = 1;
    private static final String nom = "Dextérité";

    public Dexterite() {
        super(IdCaracteristique, nom);
    }

    public Dexterite(int valeur, Espece espece) {
        super(IdCaracteristique, nom, valeur, espece);
    }
}
