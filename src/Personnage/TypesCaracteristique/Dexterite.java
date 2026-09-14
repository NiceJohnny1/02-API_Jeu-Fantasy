package Personnage.TypesCaracteristique;

import Personnage.Caracteristique;
import Personnage.Espece;

public class Dexterite extends Caracteristique {
    private int IdCaracteristique = 1;
    private String nom = "Dextérité";

    public Dexterite(int valeur, Espece espece) {
        super(valeur, espece);
    }
}
