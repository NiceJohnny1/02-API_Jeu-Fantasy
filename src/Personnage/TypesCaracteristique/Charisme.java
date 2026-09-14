package Personnage.TypesCaracteristique;

import Personnage.Caracteristique;
import Personnage.Espece;

public class Charisme extends Caracteristique {
    private int IdCaracteristique = 5;
    private String nom = "Charisme";

    public Charisme(int valeur, Espece espece) {
        super(valeur, espece);
    }
}
