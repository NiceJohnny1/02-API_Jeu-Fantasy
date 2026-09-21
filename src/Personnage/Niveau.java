package Personnage;

import Personnage.TypesCaracteristique.Constitution;

import java.util.HashMap;

public class Niveau {
    private int pointsExperience;
    private int niveauActuel;
    private HashMap<Integer, Integer> experienceRequisPourNiveau;
    // private final Vie vieHeros;
    // private final ClasseHeros classeHeros;
    private final Constitution constitutionHeros;

    public Niveau(/*ClasseHeros classeHeros, Vie vie, */Constitution caracteristiqueConstitution) {
        pointsExperience = 0;
        niveauActuel = 1;

        experienceRequisPourNiveau = new HashMap<>();

        experienceRequisPourNiveau.put(2, 300);
        experienceRequisPourNiveau.put(3, 900);
        experienceRequisPourNiveau.put(4, 2700);
        experienceRequisPourNiveau.put(5, 6500);

        // this.classeHeros = classeHeros;
        // vieHeros = vie;
        constitutionHeros = caracteristiqueConstitution;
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

        // vieHeros.augmentationVieMax(Math.max(1, classeHeros.getPointsVieBase / 2 + constitutionHeros.getModificateur()));
    }

    public final int getPointsExperience() {
        return pointsExperience;
    }

    public final int getNiveauActuel() {
        return niveauActuel;
    }
}
