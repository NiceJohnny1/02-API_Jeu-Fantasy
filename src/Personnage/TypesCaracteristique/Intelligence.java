package Personnage.TypesCaracteristique;

import Personnage.Caracteristique;
import Personnage.Espece;

public class Intelligence extends Caracteristique {
    private static final int ID_CARACTERISTIQUE = 3;
    private static final String NOM = "Intelligence";

    public Intelligence() {
        super(ID_CARACTERISTIQUE, NOM);
    }

    public Intelligence(int valeur, Espece espece) {
        super(ID_CARACTERISTIQUE, NOM, valeur, espece);
    }
}
