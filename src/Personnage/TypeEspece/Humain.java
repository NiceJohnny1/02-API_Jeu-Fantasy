package Personnage.TypeEspece;

import Personnage.Espece;

public class Humain extends Espece {
    private static final int IdEspece = 0;
    private static final String nom = "Humain";
    private static final int bonusForce = 1;
    private static final int bonusDexterite = 1;
    private static final int bonusConstitution = 1;
    private static final int bonusIntelligence = 1;
    private static final int bonusSagesse = 1;
    private static final int bonusCharisme = 1;

    public Humain() {
        super(IdEspece, nom, bonusForce, bonusDexterite, bonusConstitution, bonusIntelligence, bonusSagesse, bonusCharisme);
    }
}
