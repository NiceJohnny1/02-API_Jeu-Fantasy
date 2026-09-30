package Personnage.TypesCaracteristique;

import Personnage.Caracteristique;
import Personnage.Espece;

public class Dexterite extends Caracteristique {
    private static final int ID_CARACTERISTIQUE = 1;
    private static final String NOM = "Dextérité";

    public Dexterite() {
        super(ID_CARACTERISTIQUE, NOM);
    }

    public Dexterite(int valeur, Espece espece) {
        super(ID_CARACTERISTIQUE, NOM, valeur, espece);
    }
}
