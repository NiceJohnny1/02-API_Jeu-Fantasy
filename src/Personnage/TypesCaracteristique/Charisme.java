package Personnage.TypesCaracteristique;

import Personnage.Caracteristique;
import Personnage.Espece;

public class Charisme extends Caracteristique {
    private static final int IdCaracteristique = 5;
    private static final String nom = "Charisme";

    public Charisme() {
        super(IdCaracteristique, nom);
    }

    public Charisme(int valeur, Espece espece) {
        super(IdCaracteristique, nom, valeur, espece);
    }
}
