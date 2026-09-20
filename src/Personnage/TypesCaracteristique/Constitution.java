package Personnage.TypesCaracteristique;

import Personnage.Caracteristique;
import Personnage.Espece;

public class Constitution extends Caracteristique {
    private static final int IdCaracteristique = 2;
    private static final String nom = "Constitution";

    public Constitution() {
        super(IdCaracteristique, nom);
    }

    public Constitution(int valeur, Espece espece) {
        super(IdCaracteristique, nom, valeur, espece);
    }
}
