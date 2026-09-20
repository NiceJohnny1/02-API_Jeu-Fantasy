package Personnage.TypeEspece;

import Personnage.Espece;

public class Nain extends Espece {
    private static final int IdEspece = 2;
    private static final String nom = "Nain";
    private static final int bonusForce = 1;
    private static final int bonusDexterite = 0;
    private static final int bonusConstitution = 2;
    private static final int bonusIntelligence = 0;
    private static final int bonusSagesse = 0;
    private static final int bonusCharisme = 0;

    public Nain() {
        super(IdEspece, nom, bonusForce, bonusDexterite, bonusConstitution, bonusIntelligence, bonusSagesse, bonusCharisme);
    }
}
