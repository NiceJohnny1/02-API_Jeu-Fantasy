package Personnage.TypeEspece;

import Personnage.Espece;

public class Nain extends Espece {
    private static final int ID_ESPECE = 2;
    private static final String NOM = "Nain";
    private static final int BONUS_FORCE = 1;
    private static final int BONUS_DEXTERITE = 0;
    private static final int BONUS_CONSTITUTION = 2;
    private static final int BONUS_INTELLIGENCE = 0;
    private static final int BONUS_SAGESSE = 0;
    private static final int BONUS_CHARISME = 0;

    public Nain() {
        super(ID_ESPECE, NOM, BONUS_FORCE, BONUS_DEXTERITE, BONUS_CONSTITUTION, BONUS_INTELLIGENCE, BONUS_SAGESSE, BONUS_CHARISME);
    }
}
