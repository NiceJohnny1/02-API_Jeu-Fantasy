package Personnage.TypesCaracteristique;

import Personnage.Caracteristique;
import Personnage.Espece;

public class Constitution extends Caracteristique {
    private static final int ID_CARACTERISTIQUE = 2;
    private static final String NOM = "Constitution";

    public Constitution() {
        super(ID_CARACTERISTIQUE, NOM);
    }

    public Constitution(int valeur, Espece espece) {
        super(ID_CARACTERISTIQUE, NOM, valeur, espece);
    }
}
