package Personnage;

import java.util.Objects;

/**
 * Nom d'un héros. Un NomHeros qui existe est forcément valide.
 * L'unicité dans le système n'est PAS vérifiée ici : elle appartient au registre des héros.
 */
public class NomHeros {

    private static final int LONGUEUR_MIN = 2;
    private static final int LONGUEUR_MAX = 30;

    private final String nom;

    public NomHeros(String nom) {
        // Garde-fous en séquence. L'ordre compte :
        // null d'abord, puis longueur, puis les règles sur les caractères.

        if (nom == null) {
            throw new IllegalArgumentException("Le nom du héros est obligatoire.");
        }

        if (nom.length() < LONGUEUR_MIN || nom.length() > LONGUEUR_MAX) {
            throw new IllegalArgumentException(
                "Le nom du héros doit contenir entre " + LONGUEUR_MIN
                + " et " + LONGUEUR_MAX + " caractères.");
        }

        if (nom.startsWith(" ") || nom.endsWith(" ")) {
            throw new IllegalArgumentException(
                "Le nom du héros ne peut pas commencer ou finir par un espace.");
        }

        // Espace accepté ("Jean Pierre" est valide).
        // Accents refusés : décision à confirmer avec le client.
        if (!nom.matches("[a-zA-Z ]+")) {
            throw new IllegalArgumentException(
                "Le nom du héros ne peut contenir que des lettres et des espaces.");
        }

        // Assignation en dernier : toutes les règles sont respectées.
        this.nom = nom;
    }

    public String valeur() {
        return nom;
    }

    // Insensible à la casse : "Thorin" et "thorin" sont le même nom.
    // Interprétation de "unique dans tout le système", à confirmer avec le client.
    @Override
    public boolean equals(Object autre) {
        if (this == autre) return true;
        if (!(autre instanceof NomHeros)) return false;
        return this.nom.equalsIgnoreCase(((NomHeros) autre).nom);
    }

    // Normalise la casse aussi, sinon le contrat equals/hashCode serait violé.
    @Override
    public int hashCode() {
        return Objects.hash(nom.toLowerCase());
    }

    @Override
    public String toString() {
        return nom;
    }
}
