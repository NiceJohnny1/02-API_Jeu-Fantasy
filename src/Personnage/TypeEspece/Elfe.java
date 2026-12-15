package Personnage.TypeEspece;

import Personnage.Espece;

public class Elfe extends Espece {
    private static final int ID_ESPECE = 1;
    private static final String NOM = "Elfe";
    private static final int BONUS_FORCE = 0;
    private static final int BONUS_DEXTERITE = 2;
    private static final int BONUS_CONSTITUTION = 0;
    private static final int BONUS_INTELLIGENCE = 1;
    private static final int BONUS_SAGESSE = 0;
    private static final int BONUS_CHARISME = 0;

    public Elfe() {
        super(ID_ESPECE, NOM, BONUS_FORCE, BONUS_DEXTERITE, BONUS_CONSTITUTION, BONUS_INTELLIGENCE, BONUS_SAGESSE, BONUS_CHARISME);
    }
}
