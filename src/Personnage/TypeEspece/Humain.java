package Personnage.TypeEspece;

import Personnage.Espece;

public class Humain extends Espece {
    private static final int ID_ESPECE = 0;
    private static final String NOM = "Humain";
    private static final int BONUS_FORCE = 1;
    private static final int BONUS_DEXTERITE = 1;
    private static final int BONUS_CONSTITUTION = 1;
    private static final int BONUS_INTELLIGENCE = 1;
    private static final int BONUS_SAGESSE = 1;
    private static final int BONUS_CHARISME = 1;

    public Humain() {
        super(ID_ESPECE, NOM, BONUS_FORCE, BONUS_DEXTERITE, BONUS_CONSTITUTION, BONUS_INTELLIGENCE, BONUS_SAGESSE, BONUS_CHARISME);
    }
}
