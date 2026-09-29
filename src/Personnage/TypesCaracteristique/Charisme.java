package Personnage.TypesCaracteristique;

import Personnage.Caracteristique;
import Personnage.Espece;

public class Charisme extends Caracteristique {
    private static final int ID_CARACTERISTIQUE = 5;
    private static final String NOM = "Charisme";

    public Charisme() {
        super(ID_CARACTERISTIQUE, NOM);
    }

    public Charisme(int valeur, Espece espece) {
        super(ID_CARACTERISTIQUE, NOM, valeur, espece);
    }
}
