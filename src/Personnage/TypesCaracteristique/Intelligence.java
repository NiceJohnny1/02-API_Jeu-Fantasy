package Personnage.TypesCaracteristique;

import Personnage.Caracteristique;
import Personnage.Espece;

public class Intelligence extends Caracteristique {
    private static final int IdCaracteristique = 3;
    private static final String nom = "Intelligence";

    public Intelligence() {
        super(IdCaracteristique, nom);
    }

    public Intelligence(int valeur, Espece espece) {
        super(IdCaracteristique, nom, valeur, espece);
    }
}
