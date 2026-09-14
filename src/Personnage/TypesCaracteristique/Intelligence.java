package Personnage.TypesCaracteristique;

import Personnage.Caracteristique;
import Personnage.Espece;

public class Intelligence extends Caracteristique {
    private int IdCaracteristique = 3;
    private String nom = "Intelligence";

    public Intelligence(int valeur, Espece espece) {
        super(valeur, espece);
    }
}
