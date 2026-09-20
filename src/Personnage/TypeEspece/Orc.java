package Personnage.TypeEspece;

import Personnage.Espece;

public class Orc extends Espece {
    private static final int IdEspece = 3;
    private static final String nom = "Orc";
    private static final int bonusForce = 2;
    private static final int bonusDexterite = 0;
    private static final int bonusConstitution = 1;
    private static final int bonusIntelligence = -1;
    private static final int bonusSagesse = 0;
    private static final int bonusCharisme = 0;

    public Orc() {
        super(IdEspece, nom, bonusForce, bonusDexterite, bonusConstitution, bonusIntelligence, bonusSagesse, bonusCharisme);
    }
}
