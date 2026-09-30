package Personnage;

import Personnage.TypesCaracteristique.*;

import java.util.HashMap;

public abstract class Espece {
    private int IdEspece;
    private String nom;
    private HashMap<String, Integer> mapBonusCaracteristiques;

    public Espece(int IdEspece, String nom, int bonusForce, int bonusDexterite, int bonusConstitution, int bonusIntelligence, int bonusSagesse, int bonusCharisme) {
        this.IdEspece = IdEspece;
        this.nom = nom;
        this.mapBonusCaracteristiques = new HashMap<>();

        mapBonusCaracteristiques.put(new Force().getNom(), bonusForce);
        mapBonusCaracteristiques.put(new Dexterite().getNom(), bonusDexterite);
        mapBonusCaracteristiques.put(new Constitution().getNom(), bonusConstitution);
        mapBonusCaracteristiques.put(new Intelligence().getNom(), bonusIntelligence);
        mapBonusCaracteristiques.put(new Sagesse().getNom(), bonusSagesse);
        mapBonusCaracteristiques.put(new Charisme().getNom(), bonusCharisme);
    }

    public final int getIdEspece() {
        return IdEspece;
    }

    public final String getNom() {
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
