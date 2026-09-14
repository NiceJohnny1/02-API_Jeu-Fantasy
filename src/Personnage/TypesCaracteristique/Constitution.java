package Personnage.TypesCaracteristique;

import Personnage.Caracteristique;
import Personnage.Espece;

public class Constitution extends Caracteristique {
    private int IdCaracteristique = 2;
    private String nom = "Constitution";

    public Constitution(int valeur, Espece espece) {
        super(valeur, espece);
    }
}
