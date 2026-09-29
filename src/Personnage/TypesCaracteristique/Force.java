package Personnage.TypesCaracteristique;

import Personnage.Caracteristique;
import Personnage.Espece;

public class Force extends Caracteristique {
    private static final int ID_CARACTERISTIQUE = 0;
    private static final String NOM = "Force";

    public Force() {
        super(ID_CARACTERISTIQUE, NOM);
    }

    public Force(int valeur, Espece espece) {
        super(ID_CARACTERISTIQUE, NOM, valeur, espece);
    }
}
