package Personnage.TypeEspece;

import Personnage.Espece;

public class Elfe extends Espece {
    private static final int IdEspece = 1;
    private static final String nom = "Elfe";
    private static final int bonusForce = 0;
    private static final int bonusDexterite = 2;
    private static final int bonusConstitution = 0;
    private static final int bonusIntelligence = 1;
    private static final int bonusSagesse = 0;
    private static final int bonusCharisme = 0;

    public Elfe() {
        super(IdEspece, nom, bonusForce, bonusDexterite, bonusConstitution, bonusIntelligence, bonusSagesse, bonusCharisme);
    }
}
