package Personnage;

import Personnage.TypesCaracteristique.*;

import java.util.HashMap;

public abstract class Espece {
    private static int IdEspece;
    private static String nom;
    private HashMap<String, Integer> mapBonusCaracteristiques = new HashMap<>();

    public Espece(int bonusForce, int bonusDexterite, int bonusConstitution, int bonusIntelligence, int bonusSagesse, int bonusCharisme) {
        mapBonusCaracteristiques.put(Force.getNom(), bonusForce);
        mapBonusCaracteristiques.put(Dexterite.getNom(), bonusDexterite);
        mapBonusCaracteristiques.put(Constitution.getNom(), bonusConstitution);
        mapBonusCaracteristiques.put(Intelligence.getNom(), bonusIntelligence);
        mapBonusCaracteristiques.put(Sagesse.getNom(), bonusSagesse);
        mapBonusCaracteristiques.put(Charisme.getNom(), bonusCharisme);
    }

    public static int getIdEspece() {
        return IdEspece;
    }

    public static String getNom() {
        return nom;
    }

    public final int getBonusCarateristique(String nomCaracteristique) {
        if (!mapBonusCaracteristiques.containsKey(nomCaracteristique)) {
            // envoyer erreur personnalisée ?
            throw new IllegalArgumentException("Nom de caractéristique invalide");
        }

        return mapBonusCaracteristiques.get(nomCaracteristique);
    }
}
