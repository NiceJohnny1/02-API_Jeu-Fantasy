package Personnage.TypesCaracteristique;

import Personnage.Caracteristique;
import Personnage.Espece;

public class Sagesse extends Caracteristique {
    private int IdCaracteristique = 4;
    private String nom = "Sagesse";

    public Sagesse(int valeur, Espece espece) {
        super(valeur, espece);
    }
}
