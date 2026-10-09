package Personnage;

import java.util.HashMap;

public class ListeCaracteristiques {
    private HashMap<Caracteristique, Integer> listeValeurs;

    public ListeCaracteristiques(int[] tabValeurs, Espece espece) {
        if (Caracteristique.values().length != tabValeurs.length) {
            throw new IllegalArgumentException("Nombre de valeurs de caractéristiques entrées différents du nombre de caractéristiques possibles");
        }

        listeValeurs = new HashMap<>();

        for (Caracteristique c : Caracteristique.values()) {
            int valeur = tabValeurs[c.ordinal()];

            if (valeur < 3 || valeur > 18) {
                // envoyer erreur personnalisée ?
                throw new IllegalArgumentException("Valeur de caractéristique '" + c.getNom() + "' invalide");
            }

            if (espece != null) {
                valeur += espece.getBonusCarateristique(c.getNom());

                if (valeur < 3 || valeur > 20) {
                    // envoyer erreur personnalisée
                    return;
                }
            }

            listeValeurs.put(c, valeur);
        }
    }

    public final int getValeur(Caracteristique caracteristique) {
        return listeValeurs.get(caracteristique);
    }

    public final int getModificateur(Caracteristique caracteristique) {
        return (int) Math.floor((getValeur(caracteristique) - 10) / 2.0);
    }
}
