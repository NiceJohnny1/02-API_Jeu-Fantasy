package Personnage;

import java.util.HashMap;

public abstract class Espece {
    private int IdEspece;
    private String nom;
    private HashMap<Caracteristique, Integer> mapBonusCaracteristiques;

    public Espece(int IdEspece, String nom, int bonusForce, int bonusDexterite, int bonusConstitution, int bonusIntelligence, int bonusSagesse, int bonusCharisme) {
        this.IdEspece = IdEspece;
        this.nom = nom;
        this.mapBonusCaracteristiques = new HashMap<>();

        mapBonusCaracteristiques.put(Caracteristique.FORCE, bonusForce);
        mapBonusCaracteristiques.put(Caracteristique.DEXTERITE, bonusDexterite);
        mapBonusCaracteristiques.put(Caracteristique.CONSTITUTION, bonusConstitution);
        mapBonusCaracteristiques.put(Caracteristique.INTELLIGENCE, bonusIntelligence);
        mapBonusCaracteristiques.put(Caracteristique.SAGESSE, bonusSagesse);
        mapBonusCaracteristiques.put(Caracteristique.CHARISME, bonusCharisme);
    }

    public final int getIdEspece() {
        return IdEspece;
    }

    public final String getNom() {
        return nom;
    }

    public final int getBonusCarateristique(Caracteristique caracteristique) {
        if (!mapBonusCaracteristiques.containsKey(caracteristique)) {
            // envoyer erreur personnalisée ?
            throw new IllegalArgumentException("Caractéristique invalide");
        }

        return mapBonusCaracteristiques.get(caracteristique);
    }
}
