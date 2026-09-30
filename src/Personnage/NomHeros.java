package Personnage;

import java.util.Objects;

public class NomHeros {

    private static final int LONGUEUR_MIN = 2;
    private static final int LONGUEUR_MAX = 30;

    private final String nom;

    public NomHeros(String nom) {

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

        // Attention: accents refusés
        if (!nom.matches("[a-zA-Z ]+")) {
            throw new IllegalArgumentException(
                "Le nom du héros ne peut contenir que des lettres et des espaces.");
        }

        this.nom = nom;
    }

    public String valeur() {
        return nom;
    }

    @Override
    public boolean equals(Object autre) {
        if (this == autre) return true;
        if (!(autre instanceof NomHeros)) return false;
        return this.nom.equalsIgnoreCase(((NomHeros) autre).nom);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nom.toLowerCase());
    }

    @Override
    public String toString() {
        return nom;
    }
}
