package Personnage.TypesCaracteristique;

import Personnage.Caracteristique;
import Personnage.Espece;

public class Sagesse extends Caracteristique {
    private static final int ID_CARACTERISTIQUE = 4;
    private static final String NOM = "Sagesse";

    public Sagesse() {
        super(ID_CARACTERISTIQUE, NOM);
    }

    public Sagesse(int valeur, Espece espece) {
        super(ID_CARACTERISTIQUE, NOM, valeur, espece);
    }
}
