package Personnage;

import java.util.HashMap;

public class Niveau {
    private int pointsExperience;
    private int niveauActuel;
    private HashMap<Integer, Integer> experienceRequisPourNiveau;
    // private final Vie vieHeros;
    // private final ClasseHeros classeHeros;
    private final ListeCaracteristiques caracteristiquesHeros;

    public Niveau(/*ClasseHeros classeHeros, Vie vie, */ListeCaracteristiques caracteristiquesHeros) {
        pointsExperience = 0;
        niveauActuel = 1;

        experienceRequisPourNiveau = new HashMap<>();

        experienceRequisPourNiveau.put(2, 300);
        experienceRequisPourNiveau.put(3, 900);
        experienceRequisPourNiveau.put(4, 2700);
        experienceRequisPourNiveau.put(5, 6500);

        // this.classeHeros = classeHeros;
        // vieHeros = vie;
        this.caracteristiquesHeros = caracteristiquesHeros;
    }

    public final void gagneExperience(int montantPointsExperience) {
        if (montantPointsExperience < 0) {
            // envoyer erreur personnalisée ?
            throw new IllegalArgumentException("Montant de points d'expérience gagnés invalide");
        }

        pointsExperience += montantPointsExperience;

        int prochainNiveau = niveauActuel + 1;

        try {
            while (pointsExperience >= experienceRequisPourNiveau.get(prochainNiveau)) {
                gagneNiveau();

                prochainNiveau = niveauActuel + 1;
            }
        } catch (NullPointerException e) {
            return;
        }
    }

    private void gagneNiveau() {
        niveauActuel++;

        pointsExperience -= experienceRequisPourNiveau.get(niveauActuel);

        // vieHeros.augmentationVieMax(Math.max(1, classeHeros.getPointsVieBase / 2 + caracteristiquesHeros.getModificateur(Caracteristique.CONSTITUTION)));
    }

    public final int getPointsExperience() {
        return pointsExperience;
    }

    public final int getNiveauActuel() {
        return niveauActuel;
    }
}
